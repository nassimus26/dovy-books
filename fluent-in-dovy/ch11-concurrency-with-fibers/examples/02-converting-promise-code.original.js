async function save(id) {
  audit(id);                 // not awaited: save returns before the audit ends
  return `saved ${id}`;
}
