function windows(){
            let oy = 68;
            for (let i = 0,i<3,i++) {
                let ox = 90;
                for(let k = 0,k<2,k++){
                    var windows = document.createElementNS('http://www.w3.org/2000/svg',"rect");
                    windows.setAttribute("x","${ox}");
                    windows.setAttribute("y","${oy}");
                    windows.setAttribute("width","200");
                    windows.setAttribute("height","500");
                    windows.setAttribute("color","white");
                    svg.appendChild(windows);
                    ox = ox + 20;
                }
                oy = oy + 68;         
            }
        }