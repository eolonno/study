async function hash(string) {
	const utf8 = new TextEncoder().encode(string);
	const hashBuffer = await crypto.subtle.digest('SHA-256', utf8);
	const hashArray = Array.from(new Uint8Array(hashBuffer));
	const hashHex = hashArray
		.map(bytes => bytes.toString(16).padStart(2, '0'))
		.join('');
	return hashHex;
}

async function hashOnClick() {
	const input = document.querySelector('#input').value;
	const output = document.querySelector('#output');
	output.value = await hash(input);

	let t1 = Date.now();
	for (let i = 0; i < 1000; i++) await hash(input);
	let t2 = Date.now();

	const time = document.querySelector('#time');
	time.innerHTML = `Time x1000: ${t2 - t1}ms`;
}
