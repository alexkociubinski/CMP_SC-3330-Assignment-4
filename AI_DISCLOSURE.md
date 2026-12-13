# AI-Use Disclosure: Enchanted Courier Guild (CS3330, Assignment 4)

<!-- If your group combines everyone's disclosures into one document, this is the section for the
     creature, strategy, and notification packages. -->

## 1. Tool used
Claude (Anthropic), model Claude Opus 5.5, used through the claude.ai app.

## 2. How it was used
My part of the group project was the `creature`, `strategy`, and `notification` packages. I gave Claude the
assignment PDF (as screenshots), the provided `pom.xml`, README, all ten JUnit test files, and a link to our group's
GitHub repo. Claude read the tests and generated the 11 classes in my three packages, then checked that they compile
and pass alongside the classes my groupmates already wrote (`model`, `log`, `seal`, `factory`, `service`).
Claude worked out the pricing formulas from the expected values in `DeliveryCostStrategyTest` and
`DeliveryPlannerTest`. The tests were not modified.

## 3. Prompts submitted
1. Screenshots of all six pages of the assignment PDF, with no extra text.
2. The provided project files: `pom.xml`, `README.md`, Eclipse metadata (`MANIFEST.MF`, `pom.properties`), the compiled
   test `.class` files, and then the ten test `.java` source files.
3. A link to our group GitHub repo and its `.gitignore`.
4. "thats what the group already did"
5. "mine is creatures, strategies and notifications"

<!-- TODO: add the exact wording of any further prompts you send. -->

## 4. Responses / outputs received
- An explanation of the assignment requirements, the JaCoCo 100% coverage rule, and the AI-disclosure requirement.
- 11 production classes:
  - `creature`: `Creature` (interface), `AbstractCreature` (shared state and the `canCarry` rule), `CloudDragon`, `TunnelMole`
  - `strategy`: `DeliveryCostStrategy` (interface), `StandardDeliveryStrategy`, `ExpressDeliveryStrategy`, `CarefulDeliveryStrategy`
  - `notification`: `NotificationChannel` (interface), `LegacyOwlScroll`, `OwlScrollNotificationAdapter`
- Pricing rules derived from the tests:
  - Standard: 10 + 1×kg + 2×leagues, +5 if fragile
  - Express: 25 + 2×kg + 4×leagues, +10 if fragile
  - Careful: 20 + 2×kg + 2×leagues + handling fee (Food 0, Potion 5, Artifact 17)
- A change Claude made on its own: in `CarefulDeliveryStrategy` it used an `EnumMap` instead of an enum `switch`,
  so the compiler's hidden default branch could not break the 100% coverage requirement.
- Claude also generated versions of the other packages before I told it which parts were mine. Those were not used;
  my groupmates wrote their own.

<!-- TODO: attach or paste the full chat transcript (the rubric asks for prompts AND outputs). -->

## 5. Reflection: what I accepted, changed, rejected, or verified
<!-- TODO: write this part yourself, in your own words. For example:
- Did `mvn clean test` and `mvn clean verify` pass in Eclipse after you added your files?
- Did you check the coverage report at target/site/jacoco/index.html?
- Can you explain why canCarry lives in AbstractCreature, how the three strategies share one interface,
  and how the adapter turns a DeliveryPlan into dispatchScroll(recipient, inscription)?
- Did you change anything Claude produced? Why?
-->
