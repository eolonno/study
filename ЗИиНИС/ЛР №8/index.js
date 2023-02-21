class PseudoRSA {
	constructor() {
		this._a = [5n, 10n, 15n, 20n, 25n, 30n, 35n];
		this._x = [10n ** 3n, 10n ** 4n, 10n ** 5n, 10n ** 6n, 10n ** 7n];
		this._n =
			93247632741278362174632624712784324943298498437563268956743865718278657182657324671265762357185783657836957632597856173864765372473682367314324753894092347139278971432758314942589023532470613235015734031758903297543065725637215790682537591418502357381658230753283165786125907189175015676715231852368592159823n;
		this._arr = [];
		this._timeArr = [];
		this.calculate();
	}

	calculate() {
		this._arr[0] = ['x/a', ...this._a];
		this._timeArr[0] = ['x/a (time)', ...this._a];

		for (let i = 1; i <= this._x.length; i++) {
			this._arr[i] = [];
			this._arr[i][0] = this._x[i - 1];
			this._timeArr[i] = [];
			this._timeArr[i][0] = this._x[i - 1];
		}

		for (let i = 0; i < this._x.length; i++) {
			for (let j = 0; j < this._a.length; j++) {
				let t1 = Date.now();
				this._arr[i + 1][j + 1] = Number(
					this._a[j] ** this._x[i] % this._n
				).toExponential(3);
				let t2 = Date.now();
				this._timeArr[i + 1][j + 1] = t2 - t1;
			}
		}
	}

	table(arr) {
		return `<table><tbody>${arr
			.map(i => `<tr>${i.map(i => `<th>${i}</th>`).join('')}</tr>`)
			.join('')}</tbody></table>`;
	}

	get a() {
		return 'a = ' + this._a.join(', ');
	}

	get x() {
		return 'x = ' + this._x.join(', ');
	}

	get n() {
		return 'n = ' + this._n + ', (1024bit)';
	}

	get arr() {
		return this.table(this._arr);
	}

	get timeArr() {
		return this.table(this._timeArr);
	}
}

let pseudoRSA = new PseudoRSA();

document.querySelector('#pseudoRSA_a').innerHTML = pseudoRSA.a;
document.querySelector('#pseudoRSA_x').innerHTML = pseudoRSA.x;
document.querySelector('#pseudoRSA_n').innerHTML = pseudoRSA.n;
document.querySelector('#pseudoRSA_arr').innerHTML = pseudoRSA.arr;
document.querySelector('#pseudoRSA_timeArr').innerHTML = pseudoRSA.timeArr;

const messageHandler = document.querySelector('#message');
const messageLength = document.querySelector('#length');

const RSA_privKey = document.querySelector('#RSA_privKey');
const RSA_pubKey = document.querySelector('#RSA_pubKey');
const RSA_cypher = document.querySelector('#RSA_cypher');
const RSA_length = document.querySelector('#RSA_length');
const RSA_timeCypher = document.querySelector('#RSA_timeCypher');
const RSA_timeDecypher = document.querySelector('#RSA_timeDecypher');

const EG_privKey = document.querySelector('#EG_privKey');
const EG_pubKey = document.querySelector('#EG_pubKey');
const EG_cypher = document.querySelector('#EG_cypher');
const EG_length = document.querySelector('#EG_length');
const EG_timeCypher = document.querySelector('#EG_timeCypher');
const EG_timeDecypher = document.querySelector('#EG_timeDecypher');

const count = 1000;

function RSAvsEG() {
	let t1, t2;
	let msg = messageHandler.value;
	messageLength.value = msg.length;

	// EG
	let EG_Alice = Crypto(Alphabet, 69);
	let EG_Bob = Crypto(Alphabet, 69);

	EG_privKey.value = EG_Bob.priKey;
	EG_pubKey.value = EG_Bob.pubKey;

	let EG_cypherText = EG_Alice.encrypt(msg, EG_Bob.pubKey);
	EG_cypher.value = EG_cypherText;
	EG_length.value = EG_cypherText.length;

	t1 = Date.now();
	for (let i = 0; i < count; i++) {
		EG_Alice.encrypt(msg, EG_Bob.pubKey);
	}
	t2 = Date.now();
	EG_timeCypher.value = t2 - t1 + 'ms';

	t1 = Date.now();
	for (let i = 0; i < count; i++) {
		EG_Bob.decrypt(EG_cypherText);
	}
	t2 = Date.now();
	EG_timeDecypher.value = t2 - t1 + 'ms';

	// RSA
	let crypt = new JSEncrypt();
	let privKey =
		'MIICXgIBAAKBgQC8+b9yCMKLdnNOXgQBa4CvzKXUABiqFP7f/GGqk9O2CaFrLdpN' +
		'Zx1qK/MUJR3W6uHxmQp/0dIBlvw+8mTN1rUTgKnb5Y+cgZMPO2kf2bdORYKox8WN' +
		'8CqZcP5tazxFiuX/l8WRNuY+FaZ5NQxdzhhn0YlCu4e5Q3pGf6kENlFXbwIDAQAB' +
		'AoGBAKM3ol6/qigCWnzpPtRrIW61dtSwcJ0WHT0gIsrNeyHTF5QWumH4GbPF2eEg' +
		'XbFulU+yOxtDAftViPBlMyOFukZssl2FwXAvNQU7enaQyMxnLCwJASqq3ZgMdUEn' +
		'4QAt8nsXF8+Ugz8hbY2PSA8ESc6nEKAeLEcFYGIaWJSD+ukBAkEA7tWAmZOJdhA5' +
		'AvmSynKmCSV/Ajv6elmIQtNkd0VsosBcMtRaExlAefq3k9/HaMt0ijS31gkLNEp4' +
		'jex1l7KsjwJBAMqO3FGBypI1TGwRU3HK3azwZ/Y2uPrfLsRsNUUSnbgavjctklVE' +
		'B0PyUHN4UolMEZORONxt/rfB8VEwQGlT1yECQQCDhIx5hZYnro1Ghxp/YxztYnmL' +
		'SG4JG+5+Jhxn1ZIaGWVsFCW56Kjpwtd+lbcgjRES3i7xrS8/T1cNiE3FCH4fAkAF' +
		'Cn8jLCa9csQfIGNCPrk7l5QOxZfe7nT8gHDm8iqorUm0l9a/dnzzzPEBnqn3LsR1' +
		'NrUCj146doIp8hh4RpThAkEAzTrHcbOq8keFQqinxju/LSojQxgpV6IQ+2EFpTer' +
		'SAv2Urg2dXwqAGfryTHR95WG3qR4wHdHb7UGdAx14E5N0Q==';
	let pubKey =
		'MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQC8+b9yCMKLdnNOXgQBa4CvzKXU' +
		'ABiqFP7f/GGqk9O2CaFrLdpNZx1qK/MUJR3W6uHxmQp/0dIBlvw+8mTN1rUTgKnb' +
		'5Y+cgZMPO2kf2bdORYKox8WN8CqZcP5tazxFiuX/l8WRNuY+FaZ5NQxdzhhn0YlC' +
		'u4e5Q3pGf6kENlFXbwIDAQAB';
	crypt.setPrivateKey(privKey);
	crypt.setPublicKey(pubKey);
	let cdata = crypt.encrypt(msg);

	RSA_privKey.value = privKey;
	RSA_pubKey.value = pubKey;
	RSA_cypher.value = cdata;
	RSA_length.value = cdata.length;

	t1 = Date.now();
	for (let i = 0; i < count; i++) {
		crypt.encrypt(msg);
	}
	t2 = Date.now();
	RSA_timeCypher.value = t2 - t1 + 'ms';

	t1 = Date.now();
	for (let i = 0; i < count; i++) {
		crypt.decrypt(cdata);
	}
	t2 = Date.now();
	RSA_timeDecypher.value = t2 - t1 + 'ms';
}

RSAvsEG();
