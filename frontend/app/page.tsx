import { Explorer } from '@/components/explorer';
import { getSummaries } from '@/lib/data';

export default function Home() {
  return (
    <div className="space-y-6">
      <section>
        <h1 className="text-2xl font-bold">Online Assessment Knowledge Portal</h1>
        <p className="mt-2 text-sm text-zinc-600 dark:text-zinc-400">
          Tested Java 21 solutions for common OA-style problems. Public research found no verifiable
          candidate-reported PayPay questions, so every problem here is labeled <strong>inferred</strong>.
        </p>
      </section>
      <Explorer items={getSummaries()} />
    </div>
  );
}
