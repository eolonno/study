const msg = document.querySelector('#msg');
const encKey = document.querySelector('#key');
const enc = document.querySelector('#enc');

const time = document.querySelector('#time');

let isEncryption = true;

msg.addEventListener('input', encriptMsg);
enc.addEventListener('input', decriptMsg);
encKey.addEventListener('input', chooseAction);

function encriptMsg() {
	let t1 = new Date();
	enc.value = encryptByDES(msg.value, encKey.value);
	let t2 = new Date();
	time.innerHTML = t2 - t1 + ' миллисекунд ушло на зашифровку сообщения';
	isEncryption = true;
}

function decriptMsg() {
	let t1 = new Date();
	msg.value = decryptByDES(enc.value, encKey.value);
	let t2 = new Date();
	time.innerHTML = t2 - t1 + ' миллисекунд ушло на расшифровку сообщения';
	isEncryption = false;
}

function chooseAction() {
	isEncryption ? encriptMsg() : decriptMsg();
}
