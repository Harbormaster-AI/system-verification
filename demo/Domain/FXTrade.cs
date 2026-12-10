
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using demo.Contracts;

namespace demo.Domain;

public class FXTrade : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    [Length(0, int.MaxValue)]
    public required virtual long FxtradeId { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string TradeReference { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual DateOnly TradeDate { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual DateOnly SettlementDate { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual Money AmountSold { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual Money AmountBought { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual decimal Rate { get; set; }
    [Length(0, int.MaxValue)]
    public virtual Customer? Customer { get; set; }
    [Length(0, int.MaxValue)]
    public virtual Bank? Bank { get; set; }
    [Length(0, int.MaxValue)]
    public virtual ExchangeRate? ExchangeRate { get; set; }
    [Length(0, int.MaxValue)]
    public virtual Account? SourceAccount { get; set; }
    [Length(0, int.MaxValue)]
    public virtual Account? DestinationAccount { get; set; }
    [Length(0, int.MaxValue)]
    public virtual Transaction? Transaction { get; set; }
    [Length(0, int.MaxValue)]
    public virtual TradeStatus? Status { get; set; }

    public static FXTrade FromRequest(FXTradeRequest request)
    {
        return new FXTrade
        {
            Id = request.Id,
            TradeReference = request.TradeReference,
            TradeDate = request.TradeDate,
            SettlementDate = request.SettlementDate,
            AmountSold = request.AmountSold,
            AmountBought = request.AmountBought,
            Rate = request.Rate,
            Status = request.Status,
        };
    }

    public IEnumerable<ValidationResult> Validate(
        ValidationContext validationContext)
    {
        // TODO: Add custom business validation rules here.

        yield break;
    }
}
