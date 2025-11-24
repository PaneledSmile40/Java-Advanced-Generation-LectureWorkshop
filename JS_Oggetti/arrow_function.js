// Arrow function
// Le arrow function sono una sintassi più compatta per scrivere funzioni in JavaScript
// Hanno una sintassi diversa rispetto alle funzioni normali e alcune differenze nel comportamento di 'this'

// Sintassi di base di un arrow function:
// const nomeFunzione = (param1, param2, ...) => { corpo della funzione }

// Esempi:

// Forma più breve di un arrow function
// Quando ho un parametro solo posso omettere le ()
const a1 = arg => arg + 42;
// Forma più lunga di una funzione normale senza arrow
function aa1(arg) {
    return arg + 42;
}

// Quando non ho parametri devo mettere le (), queste non sono omettibili
//è un arrow function che non prende parametri e ritorna 42
const a2 = () => 42;
// Forma più lunga di una funzione normale senza arrow
function aa2() {
    return 42;
}

// Quando ho più di un parametro devo mettere le () e i parametri vanno separati da una ,
//è un arrow function che prende due parametri e ritorna la loro somma
const a3 = (a, b) => a + b;
// Forma più lunga di una funzione normale senza arrow
function aa3(a, b) {
    return a + b;
}

// Se la funzione ha più di una linea di codice
// devo mettere le {} e il return esplicito
//è un arrow function che prende un parametro, fa due operazioni e ritorna il risultato
const a4 = a => {
    let b = a * 7;
    return b / 2;
}
// Forma più lunga di una funzione normale senza arrow
function aa4(a) {
    let b = a * 7;
    return b / 2;
}

//è un arrow function che prende due parametri, fa una somma e ritorna il risultato
const a5 = (a, b) => {
    return a + b;
}
// Forma più lunga di una funzione normale senza arrow
function aa5(a, b) {
    return a + b;
}
// Invocazione della funzione che prende un parametro e ritorna
// il parametro + 42, quindi 18 + 42 = 60
let res = a1(18);

console.log(res);

