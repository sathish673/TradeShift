export function toast(type, message) {
  const el = document.createElement('div');
  el.className = 'fixed right-6 top-6 z-50 p-3 rounded-md text-sm';
  el.style.background = type === 'error' ? 'rgba(220,38,38,0.9)' : 'rgba(6,182,212,0.95)';
  el.innerText = message;
  document.body.appendChild(el);
  setTimeout(()=> el.remove(), 3000);
}
