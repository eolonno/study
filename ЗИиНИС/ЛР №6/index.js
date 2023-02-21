const lcgCount = document.querySelector('#lcgCount');
const lcgStart = document.querySelector('#lcgStart');
const rc4Message = document.querySelector('#rc4Message');

const lcgCypher = document.querySelector('#lcgCypher');
const rc4Cypher = document.querySelector('#rc4Cypher');

lcgCount.addEventListener('input', LCGencrypt);
lcgStart.addEventListener('input', LCGencrypt);
rc4Message.addEventListener('input', RC4encrypt);

function LCGencrypt() {
	let t1 = new Date();
	let cypher = LCG(+lcgCount.value.slice(0, 5), +lcgStart.value);
	let t2 = new Date();
	lcgCypher.value = 'Time: ' + (t2 - t1).toString() + '. ' + cypher.join(', ');
}

function RC4encrypt() {
	let t1 = new Date();
	let cypher = RC4(rc4Message.value);
	let t2 = new Date();
	rc4Cypher.value = 'Time: ' + (t2 - t1).toString() + '. ' + cypher.join(', ');
}
