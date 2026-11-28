
    const categoryButtons = document.querySelectorAll('.category');
    const eventItems = document.querySelectorAll('.event-item');
    const searchInput = document.getElementById('searchInput');
    const cityInput = document.getElementById('cityInput');
    const emptyState = document.getElementById('emptyState');
    let activeCategory = 'all';

    function filterEvents() {
      const query = (searchInput.value + ' ' + cityInput.value).trim().toLowerCase();
      let shown = 0;

      eventItems.forEach((item) => {
        const categoryMatch =
          activeCategory === 'all' || item.dataset.category === activeCategory;
        const text = (item.dataset.search + ' ' + item.innerText).toLowerCase();
        const searchMatch =
          !query || query.split(/\s+/).every((term) => text.includes(term));
        const visible = categoryMatch && searchMatch;

        item.classList.toggle('d-none', !visible);
        if (visible) shown++;
      });

      emptyState.style.display = shown ? 'none' : 'block';
    }

    categoryButtons.forEach((button) => {
      button.addEventListener('click', () => {
        activeCategory = button.dataset.category;
        categoryButtons.forEach((item) => {
          item.classList.toggle('active', item === button);
        });
        filterEvents();
      });
    });

    document.getElementById('searchForm').addEventListener('submit', (event) => {
      event.preventDefault();
      filterEvents();
      document.getElementById('discover').scrollIntoView({ behavior: 'smooth' });
    });

    searchInput.addEventListener('input', filterEvents);
    cityInput.addEventListener('input', filterEvents);

    document.querySelectorAll('.save-btn').forEach((button) => {
      button.addEventListener('click', () => {
        const saved = button.classList.toggle('saved');
        button.textContent = saved ? '♥' : '♡';
        button.setAttribute('aria-pressed', String(saved));
      });
    });
