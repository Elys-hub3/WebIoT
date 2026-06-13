export function findMenuByRoute(routeName, menu) {
  if (!Array.isArray(menu)) return null // 🔥 correction clé

  for (const item of menu) {
    if (item.route === routeName) return item
    if (item.children) {
      const found = findMenuByRoute(routeName, item.children)
      if (found) return found
    }
  }
  return null
}
