package edu.oop.guild.service;

import edu.oop.guild.creature.Creature;
import edu.oop.guild.factory.RealmFactory;
import edu.oop.guild.log.GuildLog;
import edu.oop.guild.model.DeliveryPlan;
import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.seal.PackageSeal;
import edu.oop.guild.strategy.DeliveryCostStrategy;

import java.util.Objects;

public class DeliveryPlanner {

  private final RealmFactory realmFactory;
  private final DeliveryCostStrategy costStrategy;
  private final GuildLog guildLog;

  public DeliveryPlanner(RealmFactory realmFactory, DeliveryCostStrategy costStrategy, GuildLog guildLog) {
    this.realmFactory = Objects.requireNonNull(realmFactory, "realmFactory must not be null");
    this.costStrategy = Objects.requireNonNull(costStrategy, "costStrategy must not be null");
    this.guildLog = Objects.requireNonNull(guildLog, "guildLog must not be null");
  }

  public DeliveryPlan plan(DeliveryRequest request) {
    Objects.requireNonNull(request, "request must not be null");

    Creature courier = realmFactory.createCourier();
    if (!courier.canCarry(request)) {
      throw new IllegalStateException(
        courier.name() + " cannot carry this delivery to " + request.getDestinationRealm().displayName());
    }

    PackageSeal seal = realmFactory.createSeal();
    String sealedLabel = seal.apply(describe(request));
    int price = costStrategy.estimateCoins(request);

    DeliveryPlan plan = new DeliveryPlan(request, courier, sealedLabel, price);
    guildLog.record(plan.summary());
    return plan;
  }

  private String describe(DeliveryRequest request) {
    return request.getPackageType().label() + " to " + request.getDestinationRealm().displayName();
  }
}