# Git Flow del progetto

Questo repository adotta una variante leggera di Git Flow pensata per iterare velocemente senza perdere disciplina.

## Branch principali
- **main**: sempre stabile e pronto al deploy.
- **develop**: integrazione continua delle funzionalità concluse.

## Branch di supporto
- **feature/<nome>**: nuove funzionalità o miglioramenti.
- **hotfix/<nome>**: correzioni urgenti da applicare a `main`.

## Regole operative
1. **Creazione branch**: parte sempre da `develop` (o `main` per i hotfix).
2. **Commit**: messaggi descrittivi e in lingua italiana/inglese, preferibilmente nello stile `feat: ...`, `fix: ...`.
3. **Pull Request**: verso `develop`, con descrizione del contesto, test eseguiti e checklist di review.
4. **Merge**: preferibilmente squash o rebase per mantenere la storia lineare.
5. **Release**: merge di `develop` in `main` con tag semantico (es. `v0.1.0`).

## Convenzioni addizionali
- Aggiungi test o esempi per ogni endpoint rilevante.
- Aggiorna la documentazione quando introduci nuove feature.
- Mantieni allineato `develop` rebasando regolarmente rispetto a `main`.
