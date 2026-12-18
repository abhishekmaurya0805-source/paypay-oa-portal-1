import type { Metadata } from 'next';
import Link from 'next/link';
import { ThemeProvider } from 'next-themes';
import { ThemeToggle } from '@/components/theme-toggle';
import './globals.css';

export const metadata: Metadata = {
  title: 'OA Knowledge Portal (unofficial)',
  description: 'Searchable online-assessment prep with tested Java solutions. Unofficial, not affiliated with PayPay.',
};

export default function RootLayout({ children }: { children: React.ReactNode }) {
  return (
    <html lang="en" suppressHydrationWarning>
      <body className="min-h-screen bg-white text-zinc-900 antialiased dark:bg-zinc-950 dark:text-zinc-100">
        <ThemeProvider attribute="class" defaultTheme="system" enableSystem>
          <header className="border-b border-zinc-200 dark:border-zinc-800">
            <div className="mx-auto flex max-w-5xl items-center justify-between px-4 py-3">
              <Link href="/" className="font-semibold">OA Knowledge Portal</Link>
              <ThemeToggle />
            </div>
          </header>
          <main className="mx-auto max-w-5xl px-4 py-6">{children}</main>
          <footer className="mx-auto max-w-5xl px-4 py-8 text-xs text-zinc-500">
            Unofficial study material. Not affiliated with or endorsed by PayPay. Problems marked &quot;inferred&quot; are
            common OA-style problems, not confirmed PayPay questions.
          </footer>
        </ThemeProvider>
      </body>
    </html>
  );
}
