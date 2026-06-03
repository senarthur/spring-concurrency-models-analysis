import http from "k6/http";
import { sleep } from "k6";

export const options = {
  stages: [
    { duration: "1m", target: 100 },
    { duration: "2m", target: 100 },

    { duration: "1m", target: 500 },
    { duration: "2m", target: 500 },

    { duration: "1m", target: 1500 },
    { duration: "2m", target: 1500 },

    { duration: "1m", target: 0 },
  ],
  timeout: "1m0s",
};

export default function newtworkLatency() {
  const PORT = __ENV.PORT || "8080";

  const url = `http://localhost:${PORT}/products/delay`;

  http.get(url);

  sleep(1);
}
