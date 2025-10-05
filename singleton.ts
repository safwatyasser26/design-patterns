
import * as readline from 'readline';

class CurrencyConverter {
    private rates: { [key: string]: number} = {};
    private static instance: CurrencyConverter;
    constructor () {
        console.log('Loading currency rates... (takes 3 seconds)');
    }

    public static async getInstance(): Promise<CurrencyConverter> {
        if(!CurrencyConverter.instance) {
            CurrencyConverter.instance = new CurrencyConverter();
            await CurrencyConverter.instance.intialize();
        }

        return CurrencyConverter.instance;
    }

    private async intialize() {
        await new Promise (resolve => setTimeout(resolve, 3000));

        this.rates = {
            USD: 1,
            EUR: 0.93,
            EGP: 49.5, 
            SAR: 3.75,
        }

        console.log('Rates Loaded');
    }

    convert(from: string, to:string, amount: number): number {
        const fromRate = this.rates[from];
        const toRate = this.rates[to];

        if (!fromRate || !toRate) throw new Error('Unknown currency"');

        return (toRate / fromRate) * amount;
    }
}

async function main() {
    const rl = readline.createInterface({
        input: process.stdin,
        output: process.stdout,
    });

    function ask(question:string): Promise<string> {
        return new Promise(resolve => rl.question(question, resolve));
    }
    while (true) {
    const amount = parseFloat(await ask("Enter Amount: "));
    const from = (await ask("From (USD, EUR, EGP, SAR): ")).toUpperCase();
    const to = (await ask("To (USD, EUR, EGP, SAR): ")).toUpperCase();

    const converter = await CurrencyConverter.getInstance();
    
    const result = converter.convert(from, to, amount);

    console.log(`💰 ${amount} ${from} = ${result.toFixed(2)} ${to}`);
}
    rl.close();

}

main();