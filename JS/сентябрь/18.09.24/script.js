/*let text = document.createElement("div");
text.style = "width:300px; height:200px; border: solid;";
text.innerHTML = "<p>При нажатии на кнопку текст в абзаце поменяется.</p>";
//text.innerHTML = "<p>При нажатии на кнопку абзац станет h3, но текст останется.</p>";
document.body.append(text);

let button = document.createElement("button");
button.innerHTML = "Change text";
document.body.append(button);

//button.onclick = function (){ text.innerHTML = "<p>Ку-ку! А я <b>жирный!<b></p>";}

button.onclick = function (){ text.innerHTML = "<h3>Абзац превратился в h3!</h3>";}

button.onclick = function (){ text.innerHTML = "<h3>При нажатии на кнопку абзац станет h3, но текст останется.</h3>";}*/

/*let a = document.createElement("input");
a.type = "text";
a.style = "width:100px; height:50px; border: solid;";
document.body.append(a);

let plus = document.createElement("div");
plus.innerHTML = "<p>+</p>";
document.body.append(plus);

let b = document.createElement("input");
b.type = "text";
b.style = "width:100px; height:50px; border: solid;";
document.body.append(b);

let ravno = document.createElement("div");
ravno.innerHTML = "<p>=</p>";
document.body.append(plus);

let text = document.createElement("div");
text.innerHTML = "<b>?<b>";
document.body.append(text);

let button = document.createElement("button");
button.innerHTML = "ravno";
document.body.append(button);

button.onclick = function (){ 
	let c = Number(a.value) + Number(b.value);
	text.innerHTML = c;
}*/

let plus1 = document.createElement("div");
plus1.innerHTML = "<p>При нажатии на кнопку текст в каждом абзаце поменяется.</p>";
document.body.append(plus1);

let plus2 = document.createElement("div");
plus2.innerHTML = "<p>При нажатии на кнопку текст в каждом абзаце поменяется.</p>";
document.body.append(plus2);

let plus3 = document.createElement("div");
plus3.innerHTML = "<p>При нажатии на кнопку текст в каждом абзаце поменяется.</p>";
document.body.append(plus3);

let plus4 = document.createElement("div");
plus4.innerHTML = "<p>При нажатии на кнопку текст в каждом абзаце поменяется.</p>";
document.body.append(plus4);

let plus5 = document.createElement("p");
plus5.innerHTML = "<h2>А я h2 и не поменяюсь!</h2>";
document.body.append(plus5);

let button = document.createElement("button");
button.innerHTML = "Change text";
document.body.append(button);

button.onclick = function (){
	let divs = document.getElementsByTagName('div');
	for(let i = 0;i< divs.length;i++){
		divs[i].innerHTML = "<h2>При нажатии на кнопку текст в каждом абзаце поменяется.</h2>"}
		 }