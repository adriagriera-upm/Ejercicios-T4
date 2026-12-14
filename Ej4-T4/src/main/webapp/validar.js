function validar(){
	
	var nombre = document.forms["formulario"]["nombre"].value;
	var temperatura = document.forms["formulario"]["temperatura"];
	var ok = true;
	
	if(parseFloat(temperatura.value) <34 || parseFloat(temperatura.value) > 43){
		
		temperatura.style.backgroundColor = "yellow";
		ok = false;
		alert("Temperatura no válida!")
		
		
	}
	
	if(nombre.value == "") {
		
		temperatura.style.backgroundColor = "yellow";
		ok = false;
		alert("Rellena el nombre!");
		
	}
	
	return ok;
	
}