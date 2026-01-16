# 🎯 Java OOP Project - POO8

[![Java](https://img.shields.io/badge/Java-11+-orange.svg)](https://www.oracle.com/java/)
[![License](https://img.shields.io/badge/Licença-MIT-blue.svg)](LICENSE)
[![Status](https://img.shields.io/badge/Status-Ativo-success.svg)]()

Projeto educacional abrangente que demonstra os conceitos fundamentais de Programação Orientada a Objetos (POO) em Java através de três módulos práticos e interativos.

## 📋 Visão Geral

Este projeto foi desenvolvido para ilustrar e consolidar os principais pilares da POO através de cenários do mundo real, incluindo:
- 🦁 Simulação de zoológico com herança e polimorfismo
- 👔 Sistema de gerenciamento de funcionários com repositórios
- 📐 Calculadora de formas geométricas com abstração

---

## 🏗️ Estrutura do Projeto

```
src/main/java/
├── Zoo/
│   ├── Animal.java              # Classe abstrata base
│   ├── Lion.java                # Implementação de Leão
│   ├── Wolf.java                # Implementação de Lobo
│   ├── Owl.java                 # Implementação de Coruja
│   ├── Runnable.java            # Interface para animais corredores
│   └── Main.java                # Demonstração do zoológico
│
├── jobs/
│   ├── Employee.java            # Entidade de funcionário
│   ├── Repository.java          # Interface de repositório
│   ├── FakeEmployeeRepository.java  # Implementação mock
│   ├── EmployeeService.java     # Serviços de negócio
│   └── Main.java                # Sistema principal
│
└── GeometryAbst/
    ├── Figura.java              # Classe abstrata de figura
    ├── Circulo.java             # Círculo
    ├── Retangulo.java           # Retângulo
    ├── Triangulo.java           # Triângulo
    └── MainFiguras.java         # Calculadora geométrica
```

---

## 🦁 Módulo 1: Simulação de Zoológico

### Descrição
Sistema que simula o comportamento de diferentes animais em um zoológico, demonstrando herança, abstração e interfaces.

### Componentes

#### `Animal` (Classe Abstrata Base)
Classe base que define propriedades e comportamentos comuns:
- **Atributos:** nome, idade, espécie
- **Métodos abstratos:** `emitirSom()`, `mover()`
- **Métodos concretos:** getters, setters, `exibirInfo()`

#### Implementações Concretas

**Lion (Leão)** 🦁
```java
- emitirSom() → "Roar!"
- mover() → "O leão está caminhando majestosamente"
- cacar() → Método específico de caça
```

**Wolf (Lobo)** 🐺
```java
- emitirSom() → "Howl!"
- mover() → "O lobo está correndo em matilha"
- Implementa interface Runnable (pode correr)
```

**Owl (Coruja)** 🦉
```java
- emitirSom() → "Hoot hoot!"
- mover() → "A coruja está voando silenciosamente"
- voar() → Método específico de voo
```

#### Interface `Runnable`
```java
public interface Runnable {
    void run();
}
```

### Exemplo de Uso
```java
Animal leao = new Lion("Simba", 5);
Animal lobo = new Wolf("Akela", 3);
Animal coruja = new Owl("Hedwig", 2);

leao.emitirSom();     // Output: Roar!
leao.mover();         // Output: O leão está caminhando majestosamente

if (lobo instanceof Runnable) {
    ((Runnable) lobo).run();  // Polimorfismo
}
```

### Conceitos Demonstrados
- ✅ Herança (extends Animal)
- ✅ Abstração (classe Animal abstrata)
- ✅ Polimorfismo (mesmos métodos, comportamentos diferentes)
- ✅ Interfaces (Runnable)
- ✅ Encapsulamento (atributos privados)

---

## 👔 Módulo 2: Sistema de Gerenciamento de Funcionários

### Descrição
Sistema completo para gerenciar registros de funcionários com operações CRUD e lógica de negócios.

### Componentes

#### `Employee` (Classe Entidade)
```java
public class Employee {
    private String id;
    private String nome;
    private String cargo;
    private double salario;
    private LocalDate dataContratacao;
    
    // Getters, setters e métodos de negócio
}
```

#### `Repository` (Interface)
Define o contrato para operações de dados:
```java
public interface Repository<T> {
    void save(T entity);
    T findById(String id);
    List<T> findAll();
    void update(T entity);
    void delete(String id);
}
```

#### `FakeEmployeeRepository` (Implementação Mock)
Implementação em memória usando `ArrayList` para testes e demonstração.

#### `EmployeeService` (Serviços de Negócio)
Lógica de negócios incluindo:
- 📝 Registrar novo funcionário
- 🔍 Buscar funcionário por ID
- 📊 Calcular anos de serviço
- 💰 Calcular bônus baseado em tempo de casa
- 📈 Aplicar aumento salarial

### Exemplo de Uso
```java
// Configurar repositório e serviço
Repository<Employee> repository = new FakeEmployeeRepository();
EmployeeService service = new EmployeeService(repository);

// Registrar funcionário
Employee novoFuncionario = new Employee(
    "001", 
    "João Silva", 
    "Desenvolvedor", 
    5000.0, 
    LocalDate.of(2020, 1, 15)
);
service.registrarFuncionario(novoFuncionario);

// Buscar funcionário
Employee funcionario = service.buscarFuncionario("001");

// Calcular anos de serviço
int anos = service.calcularAnosDeServico(funcionario);

// Calcular bônus (10% por ano de casa)
double bonus = service.calcularBonus(funcionario);

// Aplicar aumento
service.aplicarAumento(funcionario, 10.0); // 10% de aumento
```

### Regras de Negócio
- 🎁 **Bônus:** 10% do salário por ano de serviço
- 📅 **Anos de Serviço:** Calculado desde a data de contratação
- 💵 **Aumento:** Aplicado como percentual sobre salário atual

### Conceitos Demonstrados
- ✅ Interfaces e implementações
- ✅ Padrão Repository
- ✅ Separação de responsabilidades (Service Layer)
- ✅ Generics (`Repository<T>`)
- ✅ Data/Hora com LocalDate
- ✅ Collections (ArrayList, List)

---

## 📐 Módulo 3: Geometria Abstrata

### Descrição
Sistema de cálculo de propriedades geométricas para diferentes formas usando abstração.

### Componentes

#### `Figura` (Classe Abstrata)
```java
public abstract class Figura {
    protected String nome;
    
    public abstract double calcularArea();
    public abstract double calcularPerimetro();
    public abstract void exibirInformacoes();
}
```

#### Implementações

**Circulo (Círculo)** ⭕
```java
Atributos: raio
Área: π × r²
Perímetro: 2 × π × r
```

**Retangulo (Retângulo)** ▭
```java
Atributos: largura, altura
Área: largura × altura
Perímetro: 2 × (largura + altura)
```

**Triangulo (Triângulo)** △
```java
Atributos: base, altura, lado1, lado2, lado3
Área: (base × altura) / 2
Perímetro: lado1 + lado2 + lado3
```

### Exemplo de Uso
```java
// Criar formas
Figura circulo = new Circulo(5.0);
Figura retangulo = new Retangulo(4.0, 6.0);
Figura triangulo = new Triangulo(3.0, 4.0, 3.0, 4.0, 5.0);

// Calcular propriedades
System.out.println("Área do círculo: " + circulo.calcularArea());
System.out.println("Perímetro do retângulo: " + retangulo.calcularPerimetro());

// Polimorfismo com lista
List<Figura> figuras = Arrays.asList(circulo, retangulo, triangulo);
for (Figura figura : figuras) {
    figura.exibirInformacoes();
}
```

### Conceitos Demonstrados
- ✅ Classes abstratas
- ✅ Métodos abstratos vs concretos
- ✅ Herança
- ✅ Polimorfismo
- ✅ Encapsulamento de cálculos

---

## 🚀 Como Executar

### Pré-requisitos
- **Java JDK 11** ou superior
- **Maven** (opcional)
- IDE Java ou terminal

### Compilação e Execução

#### Opção 1: Compilar Tudo
```bash
# Navegar até o diretório do projeto
cd Poo8

# Compilar todos os arquivos
javac src/main/java/**/*.java -d bin

# Executar módulos
java -cp bin Zoo.Main
java -cp bin jobs.Main
java -cp bin GeometryAbst.MainFiguras
```

#### Opção 2: Compilar Individualmente

**Módulo Zoo:**
```bash
javac src/main/java/Zoo/*.java -d bin
java -cp bin Zoo.Main
```

**Módulo Jobs:**
```bash
javac src/main/java/jobs/*.java -d bin
java -cp bin jobs.Main
```

**Módulo Geometria:**
```bash
javac src/main/java/GeometryAbst/*.java -d bin
java -cp bin GeometryAbst.MainFiguras
```

#### Opção 3: Usando IDE
1. Abra o projeto na sua IDE
2. Navegue até a classe `Main` desejada
3. Execute o método `main()`

---

## 📊 Conceitos de POO Demonstrados

### 1. **Encapsulamento** 🔒
```java
public class Employee {
    private String nome;  // Atributo privado
    
    public String getNome() {  // Acesso controlado
        return nome;
    }
    
    public void setNome(String nome) {
        if (nome != null && !nome.isEmpty()) {
            this.nome = nome;
        }
    }
}
```

### 2. **Herança** 🌳
```java
public abstract class Animal {
    // Comportamentos comuns
}

public class Lion extends Animal {
    // Comportamentos específicos de leão
}
```

### 3. **Polimorfismo** 🎭
```java
Animal animal1 = new Lion("Simba", 5);
Animal animal2 = new Wolf("Akela", 3);

animal1.emitirSom();  // "Roar!"
animal2.emitirSom();  // "Howl!"
```

### 4. **Abstração** 🎨
```java
public abstract class Figura {
    public abstract double calcularArea();
}

public class Circulo extends Figura {
    @Override
    public double calcularArea() {
        return Math.PI * raio * raio;
    }
}
```

### 5. **Interfaces** 🔌
```java
public interface Runnable {
    void run();
}

public class Wolf extends Animal implements Runnable {
    @Override
    public void run() {
        System.out.println("O lobo está correndo!");
    }
}
```

---

## 📈 Diagrama de Classes

### Módulo Zoo
```
        ┌─────────────┐
        │   Animal    │ (Abstrata)
        ├─────────────┤
        │ - nome      │
        │ - idade     │
        ├─────────────┤
        │ + emitirSom()│
        │ + mover()    │
        └─────────────┘
               ▲
               │
     ┌─────────┼─────────┐
     │         │         │
┌────────┐ ┌──────┐ ┌───────┐
│  Lion  │ │ Wolf │ │  Owl  │
└────────┘ └──────┘ └───────┘
              │
              │ implements
              ▼
         ┌──────────┐
         │ Runnable │
         └──────────┘
```

---

## 🎓 Exercícios Propostos

### Nível Básico
- [ ] Adicionar novos animais (Elefante, Tigre, Águia)
- [ ] Criar método `alimentar()` na classe Animal
- [ ] Adicionar atributo `habitat` nos animais

### Nível Intermediário
- [ ] Implementar persistência real no EmployeeRepository (arquivo/banco)
- [ ] Adicionar validações de dados de entrada
- [ ] Criar novas formas geométricas (Pentágono, Hexágono)
- [ ] Implementar sistema de promoções de funcionários

### Nível Avançado
- [ ] Criar interface gráfica (GUI) para os módulos
- [ ] Implementar testes unitários (JUnit)
- [ ] Adicionar padrão Observer para notificações
- [ ] Criar API REST para o sistema de funcionários

---

## 🛠️ Tecnologias Utilizadas

- **Linguagem:** Java 11+
- **API de Data:** java.time.LocalDate
- **Collections:** ArrayList, List, Arrays
- **Paradigma:** Programação Orientada a Objetos

---

## 🤝 Contribuindo

Contribuições são bem-vindas! Para contribuir:

1. Faça um fork do projeto
2. Crie uma branch (`git checkout -b feature/NovaFuncionalidade`)
3. Commit suas mudanças (`git commit -m 'Adiciona funcionalidade X'`)
4. Push para a branch (`git push origin feature/NovaFuncionalidade`)
5. Abra um Pull Request

---

## 📄 Licença

Este projeto está licenciado sob a **Licença MIT** - veja o arquivo [LICENSE](LICENSE) para detalhes.

---

## 👨‍💻 Autor

**Bruno Gabriel**
- GitHub: [@Bruno-GabrielDev](https://github.com/Bruno-GabrielDev)
- Email: seu.email@exemplo.com

---

## 🙏 Agradecimentos

- Desenvolvido como parte do curso de Programação Orientada a Objetos
- Inspirado em exemplos práticos do mundo real
- Agradecimentos aos professores e comunidade Java

---

<div align="center">

**Feito com ☕ e Java** | Projeto POO8 © 2024

*"A programação orientada a objetos não é apenas uma técnica de programação, é uma forma de pensar sobre problemas e soluções."*

</div>