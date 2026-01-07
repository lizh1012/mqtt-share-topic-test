# Issue Description

This project is designed to demonstrate bugs in Spring Integration MQTT, version 4.0.1.
The MQTT broker used is EMQX, version 5.8.8.

## Problem Description

During testing, I have discovered two issues:

1. When using version 4.0.1, the broker shows that the client has connected successfully, but no subscription occurs (this is a newly discovered issue).
   When I downgrade to version `3.5.9`, the program works correctly. I only changed the version without modifying any code. You can pull my project to test this.

2. My program cannot receive MQTT messages from shared subscriptions.
   When I use shared subscriptions, the broker correctly recognizes the shared subscription, and according to the broker logs, the message is forwarded to the correct client.
   However, my program does not respond. I suspect the reason is that the subscribed topic is `$share/test/#`, but when the broker forwards the message, it shows as `test/#`, which causes a mismatch and prevents processing.

   Why do I have this suspicion?
    - When I subscribe to both `$share/test/#` and `test/#`, the program receives the message twice.
    - When I only subscribe to `test/#`, the program receives the message once.
    - When I only subscribe to `$share/test/#`, the program receives no message.