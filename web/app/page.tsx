async function getApiStatus() {
  const baseUrl = process.env.NEXT_PUBLIC_API_BASE_URL;
  if (!baseUrl) return "API URL not configured";
  try {
    const response = await fetch(`${baseUrl}/api/v1/health`, { cache: "no-store" });
    if (!response.ok) return `API returned ${response.status}`;
    const data = await response.json();
    return data.status === "UP" ? "Backend reachable" : "Backend status unavailable";
  } catch {
    return "Backend not reachable";
  }
}

export default async function Home() {
  const apiStatus = await getApiStatus();
  return (
    <main className="shell">
      <header className="topbar">
        <div>
          <p className="eyebrow">FOOTBALL ANALYTICS</p>
          <h1>Odds Analyzer</h1>
        </div>
        <span className="pill">PRE-MATCH · 1X2</span>
      </header>

      <section className="hero">
        <p className="eyebrow">GLOBAL COVERAGE · PROVIDER-DEPENDENT</p>
        <h2>See the market clearly.</h2>
        <p>Compare home, draw and away prices, understand market probabilities and track potential value when verified data is connected.</p>
      </section>

      <section className="grid">
        <article className="panel">
          <p className="muted">Backend connection</p>
          <h3>{apiStatus}</h3>
          <p className="muted">Provider integration is not enabled in this starter.</p>
        </article>
        <article className="panel">
          <p className="muted">Markets in release 1</p>
          <h3>Home · Draw · Away</h3>
          <p className="muted">Pre-match 1X2 only. No in-play feed.</p>
        </article>
        <article className="panel">
          <p className="muted">Data integrity</p>
          <h3>No invented odds</h3>
          <p className="muted">Missing or stale prices will be identified, not filled with guesses.</p>
        </article>
      </section>
      <footer>Odds are uncertain estimates, not guaranteed outcomes.</footer>
    </main>
  );
}
