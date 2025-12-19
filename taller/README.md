## Taller de Java – Herencia y POO

---

## Descripción

Este proyecto corresponde a un taller de **Programación Orientada a Objetos en Java**, donde se practican conceptos básicos como **clases, herencia, sobrescritura de métodos, clases abstractas, constructores y uso de ArrayList**.

El objetivo del taller es comprender cómo se relacionan las clases entre sí y cómo se reutiliza código usando herencia.

---

## Contenido del taller

### 1. Vehicle y Car

Se creó la clase `Vehicle` con el método `move()`. Luego se creó la clase `Car`, la cual hereda de `Vehicle` y agrega el método `honk()`.

### 2. Person y Student

La clase `Person` contiene los atributos `name` y `age`. La clase `Student` hereda de `Person`, agrega el atributo `grade` y el método `study()`.

### 3. Animal, Dog y Cat

La clase `Animal` tiene el método `makeSound()`. Las clases `Dog` y `Cat` heredan de `Animal` y sobrescriben este método.

### 4. Employee y Manager

La clase `Employee` tiene los atributos `name` y `salary`. La clase `Manager` hereda de `Employee` y agrega el atributo `department`.

### 5. Shape, Circle y Rectangle

Se creó la clase abstracta `Shape` con el método `calculateArea()`. Las clases `Circle` y `Rectangle` implementan este método.

### 6. Bird y Eagle

La clase `Bird` tiene el método `fly()`. La clase `Eagle` hereda de `Bird` y sobrescribe el método `fly()` utilizando `super.fly()`.

### 7. Device y Phone

La clase `Device` tiene un constructor que imprime un mensaje. La clase `Phone` hereda de `Device` y tiene su propio constructor.

### 8. Account y SavingsAccount

La clase `Account` maneja un saldo con métodos para depositar y retirar. La clase `SavingsAccount` hereda de `Account` y agrega el método `addInterest()`.

### 9. Vehículos

Se crearon las subclases `Car`, `Bike` y `Truck`, las cuales heredan de la clase `Vehicle`.

### 10. ArrayList de animales

En la clase `Main` se crea un `ArrayList<Animal>`, se agregan instancias de `Dog`, `Cat` y `Bird`, y se recorre la lista llamando al método `makeSound()`.

---

## Ejecución del programa

Al ejecutar la clase `Main`, la salida en consola es:

```
Guau
Miau
Sonido de ave
```
---

## Conclusión

Este taller permitió reforzar los conceptos básicos de la Programación Orientada a Objetos en Java, especialmente la herencia, la sobrescritura de métodos y el uso de clases abstractas.

A través de los ejercicios se pudo entender cómo las clases se relacionan entre sí y cómo se pueden reutilizar métodos usando herencia y polimorfismo.

## Autor

Diego Diaz 🧌