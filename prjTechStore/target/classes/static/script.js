document.addEventListener("DOMContentLoaded", () => {
	const cadastroForm = document.getElementById("cadastroForm");

	const pesquisaForm = document.getElementById("pesquisaForm");

	cadastroForm.addEventListener("submit", function(event) {
		event.preventDefault();
		cadastrarProduto();
	});

	pesquisaForm.addEventListener("submit", function(e) {
		e.preventDefault();
		pesquisarProduto();
	});
});


function cadastrarProduto() {

	const name = document.getElementById("name").value;
	const description = document.getElementById("description").value;
	const brand = document.getElementById("brand").value;
	const price = document.getElementById("price").value;
	const category = document.getElementById("category").value;
	const stock = document.getElementById("stock").value;
	const image = document.getElementById("image").files[0];

	const produto = {
		name : name,
		description : description,
		brand : brand,
		price: price,
		category : category,
		stock : stock		
	}

	const formData = new FormData();

	formData.append(
		"produto",
		new Blob([JSON.stringify(produto)], { type: "application/json" })
	);

	formData.append("image", image)

	fetch("http://localhost:8080/produtos", {
		method: "POST",
		body: formData
	})
		.then(data => {
			alert("Produto Cadastrado com Sucesso");
		})
		.catch(error => console.error(error))

}

function pesquisarProduto() {
	const searchId = document.getElementById("searchId").value;
	if (searchId === "") {
		alert("Digite um ID");
		return;
	}
	fetch(`http://localhost:8080/produtos/${searchId}`)
		.then(response => {

			if (response.status === 404) {
				throw new Error("Produto não encontrado");
			}

			return response.json();

		})
		.then(data => {
			document.getElementById("name").value = data.name;
			document.getElementById("description").value = data.description;
			document.getElementById("brand").value = data.brand;
			document.getElementById("price").value = data.price;
			document.getElementById("category").value = data.category;
			document.getElementById("stock").value = data.stock;
			document.getElementById("image").value = data.image;
	
			
			const resultadoPesquisa = document.getElementById("resultadoPesquisa");

			resultadoPesquisa.innerHTML = `
				<h3>ID: ${data.name}</h3>
				<img style="max-width:200px" src="data:image/jpeg;base64,${data.image}" alt="imagem do produto">
				`;

		})
		.catch(error => {
			console.error(error);
			const resultadoPesquisa = document.getElementById("resultadoPesquisa");
			resultadoPesquisa.innerHTML = "Produto não encontrado. Inserir ID válido";
		})
}