// classe Dipendente
class Dipendente {
  constructor(nome, cognome, mansione, dataNascita) {
    this.nome = nome;
    this.cognome = cognome;
    this.mansione = mansione;
    this.dataNascita = dataNascita;
  }

  renderTableRow() {
    return `<tr>
                    <td>${this.nome}</td>
                    <td>${this.cognome}</td>
                    <td>${this.dataNascita}</td>
                    <td>${this.mansione}</td>
                    <td><button onclick="eliminaDipendente(${dipendenti.indexOf(
                      this
                    )})">Elimina</button></td>
                </tr>`;
  }
}

const dipendenti = [
  new Dipendente('Paola', 'Cuccarini', 'HR', '12/10/1970'),
  new Dipendente('Silvester', 'Stallone', 'Amministratore', '06/07/1976'),
  new Dipendente('Ash', 'Ketchum', 'Netturbino', '01/01/1990'),
];

function renderizzaTabellaNew() {
  document.getElementById('table-output').innerHTML = dipendenti
    .map((d) => d.renderTableRow()) // trasforma ogni dipendente in una riga HTML
    .join(' '); // unisce tutte le righe in un’unica stringa
}
renderizzaTabellaNew();

function onSubmitDipendente(event) {
  event.preventDefault(); // blocca il ricaricamento della pagina

  const form = event.target;

  // prendo i valori dagli input (tramite il name)
  const inputNome = form.nome;
  const inputCognome = form.cognome;
  const inputMansione = form.mansione;
  const inputDataNascita = form.datanascita;

  // normalizzo la data (da YYYY-MM-DD a DD/MM/YYYY)
  const normalizeDateStr = (s) => {
    if (!s) return '';
    if (s.includes('-')) {
      const [y, m, d] = s.split('-');
      return `${d}/${m}/${y}`;
    }
    return s;
  };

  // creo un nuovo oggetto Dipendente
  const newDipendente = new Dipendente(
    inputNome.value,
    inputCognome.value,
    inputMansione.value,
    normalizeDateStr(inputDataNascita.value)
  );

  dipendenti.push(newDipendente); // lo aggiungo all’array
  renderizzaTabellaNew(); // aggiorno la tabella
  form.reset(); // pulisco il form
}

function eliminaDipendente(index) {
  if (index < 0 || index >= dipendenti.length) return;

  dipendenti.splice(index, 1); // rimuove 1 elemento all’indice indicato
  renderizzaTabellaNew(); // aggiorna la tabella
}
