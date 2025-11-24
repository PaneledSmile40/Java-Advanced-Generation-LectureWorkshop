//una callback è una funzione passata come parametro ad un'altra funzione
// la funzione che riceve la callback come parametro può invocarla quando vuole
// e passargli i parametri che vuole
//https://medium.com/@mdsiaofficial/callback-function-in-javascript-f381d77ea8fb

// Definisco una funzione che prende come parametro una callback cb
function f1(cb) {
    console.log('invocazione f1');
    console.log('f1 richiama il parametro (la callback)')
    //invoco la callback passandogli un parametro
    // e salvo il valore di ritorno in una variabile
    const res = cb('pippo');
    
    console.log('Valore ritorno della cb: ' + res);
}

function f2() {
    console.log('questa funzione è inutile');
    // Tutte le funzioni in JS implicitamente se non hanno altro return
    // fanno return undefined!!!
    // return undefined;
}

// definisco una funzione che prende un parametro e ritorna il parametro + 42
function f3(arg) {
    return arg + 42;
}

// f1(f2);

// invoco f1 passando come parametro f3
// f1 invoca f3 passando come parametro 'pippo'
// f3 ritorna 'pippo42' che viene salvato in res dentro f1
// e poi stampato a video
// quindi il valore di ritorno della cb è 'pippo42'
f1(f3);

//a cosa servono le callback?
// le callback servono per passare una funzione come parametro ad un'altra funzione
// in modo che la funzione che riceve la callback possa invocarla quando vuole
// e passargli i parametri che vuole
// in questo modo posso creare funzioni più generiche che possono essere personalizzate
// passando come parametro una funzione che fa qualcosa di specifico

// un esempio pratico è il metodo map degli array
// il metodo map prende come parametro una funzione (una callback)
// e la invoca per ogni elemento dell'array
// passando come parametro l'elemento corrente, l'indice e l'array stesso
// e crea un nuovo array con i valori di ritorno della callback

const arr = [1, 2, 3, 4, 5];

// uso il metodo map per creare un nuovo array con i valori dell'array originale + 42
//cioè per ogni elemento dell'array originale invoco la callback
// che prende come parametro l'elemento corrente e ritorna l'elemento + 42
// il risultato è un nuovo array con i valori dell'array originale + 42
// [1+42, 2+42, 3+42, 4+42, 5+42] = [43, 44, 45, 46, 47]
// la callback in questo caso è una arrow function
// che prende come parametro x e ritorna x + 42
// const arr2 = arr.map(function(x) { return x + 42; });
const arr2 = arr.map(x => x + 42);

console.log(arr2); // [43, 44, 45, 46, 47]

//quindi più semplicemente una callback è
//UNA FUNZIONE PASSATA COME PARAMETRO AD UN'ALTRA FUNZIONE!

//Quando usare una callback?
// Quando voglio creare una funzione generica che può essere personalizzata
// - passando come parametro una funzione che fa qualcosa di specifico
// ad esempio: .map(), .filter(), .sort(), ecc. degli array
// - vuoi eseguire codice dopo che un’altra operazione è finita.
// esempio: dopo aver caricato dati da un server.
// nell'esempio sopra f1() invoca la callback cb() dopo aver fatto qualcosa

