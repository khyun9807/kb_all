import { it, expect } from "vitest";
import { waitFor } from "@testing-library/vue";

it("get response user data", async () => {
  const response = await fetch("https://api.example.com/user");

  await waitFor(() => {
    expect(response.json()).resolves.toEqual({
      id: 102,
      kakaoId: "kakaoid1023",
      name: "kwon kyung hyun",
      phone: "0102886",
    });
  });
});
