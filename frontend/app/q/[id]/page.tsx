import Link from 'next/link';
import { notFound } from 'next/navigation';
import { CodeBlock } from '@/components/code-block';
import { Playground } from '@/components/playground';
import { getAllQuestions, getQuestion } from '@/lib/data';

type Params = Promise<{ id: string }>;

export const dynamicParams = false;
export function generateStaticParams() {
  return getAllQuestions().map((q) => ({ id: q.id }));
}

export async function generateMetadata({ params }: { params: Params }) {
  const q = getQuestion((await params).id);
  return { title: q ? `${q.id} ${q.title}` : 'Not found' };
}

function Section({ title, children }: { title: string; children: React.ReactNode }) {
  return (
    <section className="space-y-2">
      <h2 className="text-lg font-semibold">{title}</h2>
      {children}
    </section>
  );
}
const List = ({ items }: { items: string[] }) => (
  <ul className="list-disc space-y-1 pl-5 text-sm">{items.map((i) => <li key={i}>{i}</li>)}</ul>
);

export default async function QuestionPage({ params }: { params: Params }) {
  const q = getQuestion((await params).id);
  if (!q) notFound();
  const related = q.related.map(getQuestion).filter((r) => r !== undefined);

  return (
    <article className="space-y-8">
      <header className="space-y-2">
        <Link href="/" className="text-sm text-indigo-600 hover:underline">&larr; All problems</Link>
        <h1 className="text-2xl font-bold">{q.id}: {q.title}</h1>
        <div className="flex flex-wrap gap-2 text-xs">
          <span className="rounded bg-zinc-100 px-2 py-0.5 dark:bg-zinc-800">{q.difficulty}</span>
          {q.topics.map((t) => <span key={t} className="rounded bg-zinc-100 px-2 py-0.5 dark:bg-zinc-800">{t}</span>)}
          <span className="rounded bg-amber-100 px-2 py-0.5 text-amber-900 dark:bg-amber-900/40 dark:text-amber-200">
            {q.basis} · confidence {q.confidence}
          </span>
        </div>
      </header>
      <Section title="Description">
        <p className="text-sm">{q.description}</p>
        <List items={q.constraints} />
      </Section>
      {q.runner && (
        <Section title="Try it yourself">
          <p className="text-sm text-zinc-600 dark:text-zinc-400">
            Write your solution in Java, then run it against the sample tests or submit it against all tests. Your draft is saved in this browser.
          </p>
          <Playground
            id={q.id}
            runner={{
              starterCode: q.runner.starterCode,
              visibleTests: q.runner.tests.filter((t) => !t.hidden).map(({ input, expected }) => ({ input, expected })),
              hiddenCount: q.runner.tests.filter((t) => t.hidden).length,
            }}
          />
        </Section>
      )}
      <Section title="Sources">
        {q.reported_sources.length > 0 ? (
          <ul className="list-disc pl-5 text-sm">{q.reported_sources.map((s) => <li key={s}><a className="text-indigo-600 underline" href={s}>{s}</a></li>)}</ul>
        ) : (
          <p className="text-sm text-zinc-600 dark:text-zinc-400">{q.source_note}</p>
        )}
      </Section>
      {q.thoughtProcess && (
        <Section title="Thought process">
          <ol className="list-decimal space-y-1 pl-5 text-sm">{q.thoughtProcess.map((t) => <li key={t}>{t}</li>)}</ol>
        </Section>
      )}
      <Section title="Brute force"><p className="text-sm">{q.bruteForce}</p></Section>
      <Section title="Optimized approach">
        <p className="text-sm">{q.optimized}</p>
        <p className="text-sm"><strong>Time:</strong> {q.complexity.time} · <strong>Space:</strong> {q.complexity.space}</p>
      </Section>
      <Section title="Edge cases"><List items={q.edgeCases} /></Section>
      <Section title="Dry run"><p className="text-sm">{q.dryRun}</p></Section>
      <Section title="Interview discussion"><p className="text-sm">{q.interview}</p></Section>
      <Section title="Alternative approaches"><List items={q.alternatives} /></Section>
      <Section title="Variations"><List items={q.variations} /></Section>
      <Section title="Java 21 solution"><CodeBlock code={q.javaCode} title={`${q.title}.java`} /></Section>
      <Section title="Unit test (JUnit 5)"><CodeBlock code={q.javaTest} title="Unit test" /></Section>
      {related.length > 0 && (
        <Section title="Related problems">
          <ul className="list-disc pl-5 text-sm">
            {related.map((r) => <li key={r.id}><Link className="text-indigo-600 hover:underline" href={`/q/${r.id}`}>{r.id} {r.title}</Link></li>)}
          </ul>
        </Section>
      )}
    </article>
  );
}
