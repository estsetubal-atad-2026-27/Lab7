# ATAD 2026/27 · Laboratório 7 — Especificar, usar e implementar um ADT

| | |
|---|---|
| **Unidade curricular** | Algoritmos e Tipos Abstratos de Dados |
| **Semana** | 9 (aplica a matéria da semana 7) |
| **Duração** | 1 h 45 min |
| **Meio** | IntelliJ IDEA, Maven, JDK 21 (ou o disponível na sala) |
| **Conteúdo de suporte** | Tópicos 22–26: ADT, metodologia, interface documentada, pré/pós-condições e invariantes |
| **Trabalho** | Individual ou em grupo de 2 (à escolha dos estudantes) |

---

## 1. ADT Fraction — Representar números racionais

Na matemática, uma fração representa um número racional, que pode ser expresso como o quociente de dois números inteiros, desde que o denominador seja diferente de zero.

Por exemplo:
$$
\frac{1}{2}=\frac{2}{4}=\frac{3}{6}
$$

Embora estas expressões sejam diferentes, representam exatamente o mesmo valor.

Quando desenvolvemos programas que trabalham com frações, queremos manipular estes valores como entidades próprias, sem obrigar cada cliente a conhecer os detalhes dos cálculos ou da sua representação.

O âmbito deste laboratório é definir um **ADT Fraction** que permita representar e manipular números racionais.

### Objetivos 

No final deste laboratório deves ser capaz de:

1. Ler um **contrato** (interface + Javadoc) e identificar o que ele promete;
2. Implementar uma classe que cumpre esse contrato **sem o alterar**;
3. Estabelecer e preservar um **invariante de representação**;
4. Perceber porque é que a **forma canónica** simplifica `equals` e `hashCode`;
5. Usar os **testes fornecidos** como especificação executável e interpretar as falhas.

---

## 2. O que é fornecido

| Ficheiro | Estado                                                                                                         |
| --- |----------------------------------------------------------------------------------------------------------------|
| `pom.xml` | projeto Maven com JUnit 5; não alterar                                                                         |
| `Fraction.java` | a interface — o **contrato**; não alterar                                                                      |
| `FractionImpl.java` | esqueleto com a representação já escolhida (`num` e `den`), Javadoc do construtor e `gcd`; completar os `TODO` |
| `Main.java` | cliente de demonstração; não alterar                                                                           |
| `FractionTest.java` | testes JUnit 5 — testes à implementação; não alterar                                                                                   |

Organizados da seguinte forma:

```text
atad-lab7/
├── pom.xml
├── src/main/java/pt/estsetubal/atad/lab7/
│   ├── Fraction.java
│   ├── FractionImpl.java
│   └── Main.java
└── src/test/java/pt/estsetubal/atad/lab7/
    └── FractionTest.java
```

> [!IMPORTANT]
> Os testes unitários são a **especificação executável** — irão testar automaticamente se as operações respeitam as pré e pós-condições do contrato. Se um teste falhar, não o corrija: corrige a implementação.

---

## 3. Plano da sessão

| Parte | Tarefa                                                               | Tempo |
| :---: |----------------------------------------------------------------------| :---: |
| 1 | Introdução, clonar o projeto e ver os testes a falhar                | 10 min |
| 2 | Ler a interface e o esqueleto: contrato, representação e invariantes | 20 min |
| 3 | Normalizar: o construtor                                             | 20 min |
| 4 | Aritmética: `plus`, `times`, `negate`                                | 30 min |
| 5 | Comparação, igualdade e texto                                        | 20 min |
| 6 | Fecho: checklist e extensão                                          | 5 min |

---

## 4. Parte 1 — Clonar o projeto (10 min)

> [!TIP]
> Se o *wizard* indicar que o `Git` não está instalado na máquina, podes instalá-lo através da opção indicada.

1. Na página do repositório (Moodle ou GitHub), clica no botão 🟩 `<> Code` e copia o URL;
2. `File` → `New` → `Project from Version Control…`;
3. Escolhe a pasta onde será criado o projeto e cola o URL no campo indicado;
4. Quando o IntelliJ perguntar, aceita o carregamento do projeto **Maven** a partir do `pom.xml`;
5. Executa o programa em `Main`.
6. Abre `FractionTest` e executa os testes unitários com o triângulo verde ao lado da classe (recomendado) — ou, no terminal, `mvn test`.
7. Cria o ficheiro `notas.md` na raiz do projeto (ao lado do `pom.xml`). 

> [!IMPORTANT]
> **Notas preliminares**:
> - Verifica que o programa compila e executa; não irá ainda apresentar resultados corretos;
> - Os testes vão falhar neste momento — é esperado;
>   - Inicialmente, apenas os testes da Parte 3 estão habilitados.
>   - Saber criar testes unitários não faz parte desta UC, serão lecionados paralelamente em POO. 
> - A resposta a todas as questões deste enunciado devem ser colocadas em `notas.md`.
> A ideia é pensar e analisar antes de implementar.

---

## 5. Parte 2 — Ler o contrato na interface e a representação (20 min)

Abre no IDE `Fraction.java` e lê (e entende) o *contrato* — o comentário da interface e o de cada método.

**Resumo das assinaturas** (não substitui o Javadoc fornecido):

```java
public interface Fraction {
    int getNumerator();
    int getDenominator();

    Fraction plus(Fraction other);
    Fraction times(Fraction other);
    Fraction negate();
    boolean isLessThan(Fraction other);
}
```

Recorde os conceitos: 💡 O **invariante abstrato** caracteriza os valores abstratos válidos; o **invariante de representação**
descreve os campos que o implementam.

Abre também `FractionImpl.java`. Repara que a representação já está escolhida:
dois campos `int` finais, `num` e `den`. O invariante de representação é uma
propriedade destes campos.

A interface exige ainda que a **representação** seja canónica: o denominador é
positivo (o sinal está no numerador), o numerador e o denominador não têm
divisores comuns além de `1` (a fração é **irredutível**) e zero é
representado por `0/1`.

> [!NOTE]
> **Forma canónica.** É um invariante de representação: restringe `num` e
> `den`, não o valor racional. Por isso, `2/4` e `1/2` têm o mesmo valor
> abstrato, mas só `1/2` é uma representação válida.

✏️ **Responde em `notas.md`, antes de escrever código:**

**a)** Qual é o **invariante abstrato** de `Fraction`? (O que é que todos os
valores válidos têm em comum?)

**b)** Enuncia o **invariante de
representação** completo de `FractionImpl.java`. 

**c)** `new FractionImpl(2, 4)` e `new FractionImpl(1, 2)` devem ser
**iguais**? Que operação do contrato decide isso — e o que tem de ser verdade
na representação para que essa operação possa comparar `num` e `den`
diretamente?

**d)** O que acontece se passares `null` a `plus`, `times` ou `isLessThan`?
Onde está documentado? Porque é que essa cláusula pertence à interface?

**e)** A interface não declara `equals`, `hashCode` nem `toString`, mas o
contrato promete-os. Onde?

---

## 6. Parte 3 — Normalizar no construtor e `toString` (20 min)

Em `FractionImpl.java` a representação escolhida é `(num, den)`; o esqueleto já tem os campos
`private final int num;` e `private final int den;` e o Javadoc do construtor. 

O construtor é o único ponto de
criação; por isso, é ele que tem de garantir a forma canónica. As restantes
operações podem assumir essa garantia e limitar-se a devolver frações já
normalizadas.

### 6.1. O que é normalizar

Normalizar é, por isso, três decisões numa só: **sinal**, **divisor comum** e
**zero**.

> [!TIP]
> O `gcd` (*greatest common divisor*) é o **máximo divisor comum**: o maior
> inteiro positivo que divide dois números. Se `g = gcd(|num|, den)`, então `g`
> contém todos os fatores comuns entre o numerador e o denominador; dividir
> ambos por `g` elimina-os de uma só vez. O valor não muda, porque
> `num/den = (num/g)/(den/g)`, e o resultado fica irredutível: já não existe
> qualquer divisor comum além de `1`. Exemplo: `gcd(6, 8) = 2`, logo
> `6/8 = 3/4`.

**a)** Preenche a tabela seguinte com o resultado esperado da "normalização" que
deverá ser feita pelo construtor ou erro que não permita criar a fração.

| Entrada | `num` | `den` | Erro? | Explicação         |
| --- | :---: | :---: | --- |--------------------|
| `new FractionImpl(2, 0)` | - | - | Sim | Viola pré-condição |
| `new FractionImpl(2, 4)` | | | Não |                    |
| `new FractionImpl(-2, 4)` | | | |                    |
| `new FractionImpl(2, -4)` | | | |                    |
| `new FractionImpl(-2, -4)` | | | |                    |
| `new FractionImpl(0, 5)` | | | |                    |
| `new FractionImpl(0, -5)` | | | |                    |

### 6.2. Implementar construtor

**b)** O Javadoc do construtor documenta `den == 0` com
`IllegalArgumentException`. Onde está essa cláusula? Porque é que ela não
pertence à interface?

**c)** Completa o construtor, respeitando o seu Javadoc.

Os três `TODO` são:

```text
1) rejeitar den == 0 com IllegalArgumentException;
2) passar o sinal para o numerador;
3) dividir num e den por gcd(|num|, den).
```

Usa o `gcd` já implementado (no final da classe). 

**d)** Tem de tratar o caso do zero, e.g., (0/5) de forma separada, ou o `TODO 3)` já lida com essa situação?

**e)** Porque é que o `gcd` é calculado sobre `|num|` e não sobre `num`?
Consulta a pré-condição documentada no Javadoc do `gcd`. O que aconteceria se `num` fosse negativo?

### 6.3 Representação textual 

**f)** Implementa `toString` no formato `num/den`, **sempre** com denominador (mesmo quando é `1`). Exemplos: `1/2`, `1/1`, `-3/4`, `0/1`, `5/1`.

### 6.4 Testes

**g)** Executa o programa e verifica que as frações são apresentadas na forma canónica.

**h)** Executa os testes de `FractionTest`. Os testes da Parte 3 passam? 
- Se sim, passa à próxima parte;
- Se não, o que falhou? Identifica o problema (o nome do teste é sugestivo) e corrige a implementação.

---

## 7. Parte 4 — Aritmética (30 min)

> [!IMPORTANT]
> Não te esqueças de que `plus`, `times` e `negate` devolvem uma **nova** fração e não alteram os operandos.

### 7.1. `plus`

A fórmula de adição de frações é a seguinte:

$$\frac{a}{b} + \frac{c}{d} = \frac{a \cdot d + c \cdot b}{b \cdot d}$$

A fórmula assume $b \neq 0$ e $d \neq 0$. 

**a)** Completa o traço de $\frac{1}{2} + \frac{1}{3}$.

| Passo | Cálculo | Valor |
| --- | --- | ---: |
| numerador | `1 * 3 + 1 * 2` | |
| denominador | `2 * 3` | |

**b)** Porque é que `plus` pode assumir que `other.getDenominator() > 0`? Que parte do contrato o garante?

**c)** Implementa `plus` **sem** normalizar o resultado. Quem normaliza?


### 7.2. `times` e `negate`

**d)** $\frac{2}{3} \times \frac{3}{4}$ dá $\frac{1}{2}$. Mostra os valores intermédios antes e depois da normalização.

**e)** Implementa `times` e `negate`. 

**f)** Executa o programa. Os resultados obtidos das operações implementadas são os esperados?

**g)** Em `FractionTest` habilita os testes da Parte 4 (comenta `//@Disabled(..)`) e executa-os. Os testes da Parte 4 passam?
- Se sim, passa à próxima parte;
- Se não, o que falhou? Identifica o problema (o nome do teste é sugestivo) e corrige a implementação.

---

## 8. Parte 5 — Comparação, igualdade e custo (20 min)

### 8.1. `isLessThan`

**a)** Implementa `isLessThan` por **multiplicação cruzada**:

$$\frac{a}{b} < \frac{c}{d} \iff a \cdot d < c \cdot b \quad (b, d > 0)$$

**b)** Porque é que a comparação é válida apenas porque `b` e `d` são positivos? O que mudaria se um denominador pudesse ser negativo?

**c)** O que devolve `new FractionImpl(1, 2).isLessThan(new FractionImpl(1, 2))`? É o que querias?

### 8.2. `equals` e `hashCode`

**d)** Implementa `equals(Object)` e `hashCode()`. Podes comparar `num` e `den` **diretamente**? Porquê?

**e)** Porque é que a assinatura `public boolean equals(Fraction other)` é errada, mesmo que possa funcionar quando os dois operandos são `Fraction`?

**f)** O contrato fixa `hashCode` como `31 * num + den`. Explica porque é que a forma canónica é o que torna esta fórmula correta — e porque é que `2/4` e `1/2` têm o mesmo hash.

### 8.3. Custo

**h)** Documenta na classe `FractionImpl` o custo de `plus`, `times`, `negate` e `isLessThan`. Porque é que essa documentação não pertence à interface?

### 8.4 Testes

**i)** Executa o programa. Os resultados obtidos de `isLessThan` são os esperados?

**j)** Em `FractionTest` habilita os testes da Parte 5 (comenta `//@Disabled(..)`) e executa-os. Os testes da Parte 5 passam?
- Se sim, terminaste — se restou tempo avança para a secção **10. Extensão**;
- Se não, o que falhou? Identifica o problema (o nome do teste é sugestivo) e corrige a implementação.

---

## 9. Fecho

- [ ] O projeto compila sem erros;
- [ ] Todos os testes de `FractionTest` passam;
- [ ] Sei escrever o invariante de representação e dizer onde é garantido;
- [ ] Sei explicar porque é que `equals(Object)` e não `equals(Fraction)`;
- [ ] Sei explicar porque é que `hashCode` é `31 * num + den` e porque as operações devolvem novas frações;
- [ ] Sei onde documentar o custo (na implementação, não no contrato);
- [ ] O `notas.md` tem as respostas de todas as questões e tabelas preenchidas.

---

## 10. Extensão (se terminares antes)

### O limite do `int`

Considera a seguinte soma `1/46341 + 1/46341 = 2/46341`. Pode testar com o seguinte código:

```java
Fraction a = new FractionImpl(1, 46341);
Fraction b = new FractionImpl(1, 46341);

System.out.println("a = " + a);         // 1/46341
System.out.println("b = " + b);         // 1/46341
System.out.println(a.plus(b));         // ???
```

**Responde:**

1. A representação obtida é **válida**? Representa o **valor correto**?
2. Neste caso, o que falhou: o **invariante de representação** ou a **pós-condição** de `plus`?
3. O contrato deve incluir uma **pré-condição** (o resultado tem de ser representável em `int`), lançar uma exceção, ou mudar a representação? Justifica.

> [!NOTE]
> É a mesma distinção do exercício 7 da Ficha 7: **invariante** (o estado é válido), **limite da representação** (o valor não cabe) e **precisão** (o resultado é aproximado) são três problemas diferentes. 
O _overflow_ não viola necessariamente o invariante: o resultado pode ser canónico e, ainda assim, representar o valor errado. É uma falha da **pós-condição** (ou um caso fora do domínio, se o contrato tiver uma **pré-condição** adequada), não um problema de precisão.


### Contrato mínimo ou contrato útil

Considera as operações `minus` e `divide`.

**Responde:**

1. São operações essenciais ("contrato mínimo") ou podem ser derivadas de outras? 
2. Se consideras que `minus` e `divide` fazem parte de um "contrato útil", documenta-os como os restantes métodos do contrato, 
incluindo pré-condições e exceções, e justifica a alteração; se não, explica porque ficam como operações derivadas da implementação.

**Se optaste pelo "contrato útil"...**

3. A divisão por zero é uma **violação de pré-condição** (erro do cliente) ou um **erro de domínio** (caso previsto)? Discute as duas leituras e escolhe uma, documentando-a no Javadoc.

**a)** Implementa as operações**:

```java
public Fraction minus(Fraction other) {
    // ...
}
```

💡 Implementa-o **sem** repetir a fórmula de `plus`: usa `negate`.

```java
public Fraction divide(Fraction other) {
    // ...
}
```

**b)** Adiciona ao programa alguns testes para estas operações e verifica o resultado.

---

## 11. Erros comuns

| Erro | Efeito | Como detetar |
| --- | --- | --- |
| Normalizar só o sinal | `2/4` fica `2/4` | teste `2/4 -> 1/2` |
| Passar o sinal para o denominador | `den` negativo viola o invariante | teste em grelha |
| `gcd` calculado sobre `num` negativo | `den` fica negativo | teste `-2/4` |
| Não tratar o zero | `0/5` em vez de `0/1` | teste `0/5 -> 0/1` |
| Normalizar em `plus` e não no construtor | duas representações do mesmo valor | teste em grelha |
| `equals(Fraction)` | `equals(Object)` não é sobrescrito; `assertEquals` falha | teste de igualdade (ou `@Override`, que não compila) |
| `hashCode` dos campos não normalizados | objetos iguais com hashes diferentes | teste de hash |
| `isLessThan` com `<=` | `1/2 < 1/2` devolve `true` | teste com frações iguais |

---

## 12. Referências

- Slides do bloco 7 (semana 7) — disponíveis no Moodle;
- Exercícios de aula da semana 7 — disponíveis no Moodle;
- Documentação Java: [`Math.abs`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html#abs(int)), [`IllegalArgumentException`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/IllegalArgumentException.html), [`Objects.hash`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Objects.html#hash(java.lang.Object...));
- JUnit 5 — *User Guide*: <https://junit.org/junit5/docs/current/user-guide/>;
- Apache Maven — *Getting Started*: <https://maven.apache.org/guides/getting-started/>.
