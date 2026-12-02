// Remplace l'affichage des champs <input type="date"> par un calendrier en français.
// Le champ d'origine continue d'envoyer la date au format AAAA-MM-JJ attendu par le serveur ;
// seul le champ visible (altInput) affiche la date en JJ/MM/AAAA.
document.addEventListener('DOMContentLoaded', () => {
  if (typeof flatpickr === 'undefined') {
    return; // CDN indisponible : on garde le champ date natif du navigateur.
  }
  document.querySelectorAll('input[type="date"]').forEach((input) => {
    flatpickr(input, {
      locale: 'fr',
      dateFormat: 'Y-m-d',
      altInput: true,
      altFormat: 'd/m/Y',
      // Permet de taper la date au clavier (ex. 15/03/2026) et garde la validation "required".
      allowInput: true,
    });
  });
});
