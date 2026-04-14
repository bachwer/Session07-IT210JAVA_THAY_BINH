self.addEventListener("install", () => {
  self.skipWaiting();
});

self.addEventListener("activate", () => {
  // No caching logic yet; keep worker inert to stop 404 noise.
});
