


function woork(){
    let elem = document.getElementById("1");
    elem.classList.toggle("work");
    //elem.classList.toogle("sleep");
    setTimeout(()=> elem.classList.toggle("work"),1000)
};

