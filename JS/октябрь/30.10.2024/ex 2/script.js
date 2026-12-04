const images = document.querySelectorAll('img');
        let isDragging = false;
        let currentImage = null;
        let offsetX = 0;
        let offsetY = 0;

        images.forEach(img => {
            img.addEventListener('mousedown', (e) => {
                isDragging = true;
                currentImage = img;

                offsetX = e.clientX - img.getBoundingClientRect().left;
                offsetY = e.clientY - img.getBoundingClientRect().top;

                img.style.zIndex = 1000;
        
                e.preventDefault();
            });
        });

        document.addEventListener('mousemove', (e) => {
            if (isDragging && currentImage) {
                currentImage.style.left = `${e.clientX - offsetX}px`;
                currentImage.style.top = `${e.clientY - offsetY}px`;
            }
        });

        document.addEventListener('mouseup', () => {
            if (isDragging) {
                isDragging = false;

                currentImage.style.zIndex = '';
                currentImage = null;
            }
        });