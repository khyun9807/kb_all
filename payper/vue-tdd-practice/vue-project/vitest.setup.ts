import { beforeAll, afterAll, afterEach } from "vitest";
import { server } from "./src/mocks/node.ts";

beforeAll(() => {
  server.listen();
});
afterAll(() => {
  server.resetHandlers();
});
afterEach(() => {
  server.close();
});
