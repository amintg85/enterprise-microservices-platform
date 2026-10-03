#!/usr/bin/env bash
set -euo pipefail

order_response=$(curl --fail --silent --show-error --retry 60 --retry-delay 2 --retry-connrefused --retry-all-errors \
  -X POST http://localhost:8081/orders)
order_id=$(printf '%s' "$order_response" | python3 -c 'import json,sys; print(json.load(sys.stdin)["id"])')

for attempt in {1..60}; do
  if docker compose logs --no-color notification-service | grep -Fq "Notification sent for order $order_id"; then
    printf 'Order %s reached the notification consumer.\n' "$order_id"
    exit 0
  fi
  sleep 1
done

printf 'Order %s did not reach the notification consumer.\n' "$order_id" >&2
docker compose logs order-service payment-service notification-service >&2
exit 1