document.addEventListener('DOMContentLoaded', () => {
    const monthYear = document.getElementById('monthYear');
    const daysContainer = document.getElementById('days');
    const modal = document.getElementById('modal');
    const taskInput = document.getElementById('taskInput');
    const addTaskButton = document.getElementById('addTaskButton');
    const closeModalButton = document.getElementById('closeModalButton');

    let currentDate = new Date();
    let selectedDay;

    function renderCalendar() {
        const year = currentDate.getFullYear();
        const month = currentDate.getMonth();

        monthYear.textContent = `${year} - ${month + 1}`;

        // Очистка предыдущих дней
        daysContainer.innerHTML = '';

        // Устанавливаем первый день недели (понедельник)
        const firstDayOfWeek = currentDate.getDate() - currentDate.getDay() + 1;

        // Заполняем дни недели
        for (let i = 0; i < 7; i++) {
            const dayDate = new Date(year, month, firstDayOfWeek + i);
            const dayElement = document.createElement('div');
            dayElement.classList.add('day');
            dayElement.innerHTML = `<h3>${dayDate.getDate()}</h3>`;
            dayElement.dataset.date = dayDate.toISOString().split('T')[0]; // Сохраняем дату в формате YYYY-MM-DD

            // Добавляем обработчик клика для открытия модального окна
            dayElement.addEventListener('click', () => {
            selectedDay = dayElement.dataset.date; // Сохраняем выбранный день
                            modal.style.display = 'block';
            });

            daysContainer.appendChild(dayElement);
        }
    }

    // Обработка кнопок для переключения между неделями
    document.getElementById('prevWeek').addEventListener('click', () => {
        currentDate.setDate(currentDate.getDate() - 7);
        renderCalendar();
    });

    document.getElementById('nextWeek').addEventListener('click', () => {
        currentDate.setDate(currentDate.getDate() + 7);
        renderCalendar();
    });

    // Добавление дела
    addTaskButton.addEventListener('click', () => {
        const taskText = taskInput.value.trim();
        if (taskText && selectedDay) {
            const taskItem = document.createElement('div');
            taskItem.textContent = taskText;
            taskItem.classList.add('task');
            
            // Добавляем обработчик клика для завершения задачи
            taskItem.addEventListener('click', () => {
                taskItem.classList.toggle('completed');
            });

            // Находим соответствующий день и добавляем задачу
            const dayElements = daysContainer.children;
            for (let day of dayElements) {
                if (day.dataset.date === selectedDay) {
                    day.appendChild(taskItem);
                    break;
                }
            }

            taskInput.value = '';
            modal.style.display = 'none';
        }
    });

    // Закрытие модального окна
    closeModalButton.addEventListener('click', () => {
        modal.style.display = 'none';
        taskInput.value = '';
    });

    // Первоначальный рендеринг
    renderCalendar();
});
