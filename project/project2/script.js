const spotlightData = [
  {
    focus: 'Turning ideas into clean code',
    mood: 'Exploring, learning, and solving',
    detail: 'I enjoy making simple pages feel polished and useful'
  },
  {
    focus: 'Finding inspiration in new places',
    mood: 'Curious about cultures, routes, and experiences',
    detail: 'Travel often gives me fresh ideas for thinking and creating'
  },
  {
    focus: 'Noticing stories in small objects',
    mood: 'Calm, focused, and detail-oriented',
    detail: 'Stamp collecting keeps me connected to history and design'
  },
  {
    focus: 'Solving business cases with structure',
    mood: 'Strategic, analytical, and ready to reason',
    detail: 'I like comparing options and choosing what works best'
  }
];

const focusText = document.getElementById('focusText');
const moodText = document.getElementById('moodText');
const detailText = document.getElementById('detailText');
const shuffleButton = document.getElementById('shuffleButton');
const cards = Array.from(document.querySelectorAll('.card'));

function setSpotlight(entry) {
  focusText.textContent = entry.focus;
  moodText.textContent = entry.mood;
  detailText.textContent = entry.detail;
}

function highlightCard(card) {
  cards.forEach((item) => item.classList.remove('active'));
  card.classList.add('active');
  setSpotlight({
    focus: card.dataset.focus,
    mood: card.dataset.mood,
    detail: card.querySelector('p').textContent
  });
}

cards.forEach((card) => {
  card.addEventListener('click', () => highlightCard(card));
});

shuffleButton.addEventListener('click', () => {
  const entry = spotlightData[Math.floor(Math.random() * spotlightData.length)];
  setSpotlight(entry);
});