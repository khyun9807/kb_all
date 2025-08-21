import { http, HttpResponse } from "msw";

export const handlers = [
  http.get("https://api.example.com/user", () => {
    return HttpResponse.json({
      id: 102,
      kakaoId: "kakaoid1023",
      name: "kwon kyung hyun",
      phone: "0102886",
    });
  }),
];
