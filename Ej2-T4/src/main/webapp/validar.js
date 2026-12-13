
function validar(){
	
	var f = document.forms["formulario"];
	var altura = document.forms["formulario"]["altura"].value;
	var peso = document.forms["formulario"]["peso"].value;
	var aviso = document.getElementById("aviso");
	
	var message = "", ok = true;

	if(altura < 50 || altura > 250 || isNaN(altura)){
		message += "Altura incorrecta!";
		f["altura"].style.borderColor = "red";
		ok = false;
	}
	
	if(peso < 1 || peso > 400 || isNaN(peso)){
		f["peso"].style.borderColor = "red";
		message += "Peso incorrecto!";
		aviso.style.borderColor = "red";
		ok = false;
	}
	
	aviso.innerText = message;
	return ok;
}