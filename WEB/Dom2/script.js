function test() {
    var text_login = document.getElementById("text");
    var login = document.getElementById("login");
    var password = document.getElementById("password");
    console.log(login.value);
    console.log(password.value);
    if (login.value === "" || password.value === "") {
        alert("login");
        text_login.classList.add("work");
        text_login.classList.remove("sleep");
        setTimeout(() => text_login.classList.remove("work"), 1000);
        text_login.classList.add("sleep");
        
    }
    else if(login.value != "" || password.value != ""){
        alert(login.value + " " + password.value)
        luck1();
    }

}
function luck(){
    //исчезновение кнопки переход на регистрацию
    var btn_login = document.getElementById("btn");
    var form_login = document.getElementById("form");
    if (btn_login.style.display === "none") { btn_login.style.display = "block"; }
    else {
        btn_login.style.display = "none";
    }

    form_login.classList.add("work");
    form_login.classList.remove("sleep");
}
function luck1(){
    //исчезновение формы
    var btn_login = document.getElementById("btn");
    var form_login = document.getElementById("form");
    if (btn_login.style.display === "block") { btn_login.style.display = "none"; }
    else {
        btn_login.style.display = "block";
    }
    form_login.classList.remove("work");
    form_login.classList.add("sleep");
}