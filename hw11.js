/** @class */
class Person {
    /** @type {string} */
    name;

    /** @type {number} */
    age;

    constructor(name, age) {
        this.name = name;
        this.age = age;
    }

    /** @returns {void} */
    greet() {
        console.log("Hello, my name is " + this.name + " and I am " + this.age + " years old");
    }
}

let p = new Person("Daisy", 21);
p.greet();