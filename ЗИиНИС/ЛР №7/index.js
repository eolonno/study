let sec;
let N;
let a;
let _a;
let normSec;

function generateAll() {
	findAll();
	document.querySelector('#sec').value = sec.join(' ');
	document.querySelector('#normSec').value = normSec.join(' ');
	document.querySelector('#N').value = N;
	document.querySelector('#a').value = a;
	document.querySelector('#a1').value = _a;
}

function cypherAll() {
	document.querySelector('#cypher').value = cypher(
		document.querySelector('#message').value
	);
}

function decypherAll() {
	document.querySelector('#message').value = decypher(
		document.querySelector('#cypher').value
	);
}

function cypher(message) {
	return message
		.split('')
		.map(value => dec2bin(value.charCodeAt(0)))
		.map(value => '0'.repeat(8 - value.length) + value)
		.map(value => makeKnapsack(value.split('')))
		.join(' ');
}

function decypher(message) {
	return message
		.split(' ')
		.map(value => (value * _a) % N)
		.map(value => makeBinary(value))
		.map(value => String.fromCharCode(parseInt(value, 2)))
		.join('');
}

function makeBinary(value) {
	let d = '';
	for (let i = sec.length - 1; i >= 0; i--) {
		if (value - sec[i] >= 0) {
			value -= sec[i];
			d += '1';
		} else d += '0';
	}
	return d.split('').reverse().join('');
}

function makeKnapsack(ascii) {
	let sum = 0;
	for (let i = 0; i < ascii.length; i++) if (ascii[i] == '1') sum += normSec[i];
	return sum;
}

function findAll() {
	sec = createSuperincreasingSequence();
	N = createN(sec);
	a = findMutuallyPrimeNumber(N);
	_a = moduloInverseNumber(a, N);
	normSec = sec.map(value => (value * a) % N);
}

function dec2bin(dec) {
	return (dec >>> 0).toString(2);
}

function createSuperincreasingSequence() {
	let arr = [];
	for (let i = 0; i < 8; i++) {
		arr[i] =
			arr.reduce((prev, cur) => prev + cur, 0) + Math.ceil(Math.random() * 10);
	}
	return arr;
}

function createN(sequence) {
	return (
		sequence.reduce((prev, cur) => prev + cur, 0) +
		Math.ceil(Math.random() * 10)
	);
}

function findMutuallyPrimeNumber(firstNumber) {
	for (let i = 10 + Math.ceil(Math.random() * 10); i < firstNumber; i++) {
		if (getNod(firstNumber, i) == 1) return i;
	}
}

function moduloInverseNumber(num, mod) {
	for (let i = 1; true; i++) if ((num * i) % mod == 1) return i;
}

function getNod(num1, num2) {
	// возвращает наименьший общий делитель
	return getObsch(getDivisor(num1), getDivisor(num2)).length;
}

function getDivisor(num) {
	// находит делители числа.
	let resDiv = [];
	for (let i = 1; i <= num; i++) if (num % i == 0) resDiv.push(i);
	return resDiv;
}

function getObsch(arr1, arr2) {
	// сравнивая два массива,выводит общие делители
	return arr1.filter(value => arr2.includes(value));
}

// const lcgCount = document.querySelector('#lcgCount');
// const lcgStart = document.querySelector('#lcgStart');
// const rc4Message = document.querySelector('#rc4Message');

// const lcgCypher = document.querySelector('#lcgCypher');
// const rc4Cypher = document.querySelector('#rc4Cypher');

// lcgCount.addEventListener('input', LCGencrypt);
// lcgStart.addEventListener('input', LCGencrypt);
// rc4Message.addEventListener('input', RC4encrypt);

// function LCGencrypt() {
// 	let t1 = new Date();
// 	let cypher = LCG(+lcgCount.value.slice(0, 5), +lcgStart.value);
// 	let t2 = new Date();
// 	lcgCypher.value = 'Time: ' + (t2 - t1).toString() + '. ' + cypher.join(', ');
// }

// function RC4encrypt() {
// 	let t1 = new Date();
// 	let cypher = RC4(rc4Message.value);
// 	let t2 = new Date();
// 	rc4Cypher.value = 'Time: ' + (t2 - t1).toString() + '. ' + cypher.join(', ');
// }
