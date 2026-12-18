import { codeToHtml } from 'shiki';
import { CopyButton } from './copy-button';

export async function CodeBlock({ code, title }: { code: string; title: string }) {
  const html = await codeToHtml(code, {
    lang: 'java',
    themes: { light: 'github-light', dark: 'github-dark' },
    defaultColor: false,
  });
  return (
    <figure className="overflow-hidden rounded-lg border border-zinc-200 dark:border-zinc-800">
      <figcaption className="flex items-center justify-between border-b border-zinc-200 bg-zinc-50 px-3 py-1.5 text-xs dark:border-zinc-800 dark:bg-zinc-900">
        <span>{title}</span>
        <CopyButton text={code} />
      </figcaption>
      <div dangerouslySetInnerHTML={{ __html: html }} />
    </figure>
  );
}
