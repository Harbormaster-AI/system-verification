
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using demo.Contracts;

namespace demo.Domain;

public class ATM : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    [Length(0, int.MaxValue)]
    public required virtual long AtmId { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string TerminalId { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual Address Location { get; set; }
    [Length(0, int.MaxValue)]
    public virtual Branch? Branch { get; set; }
    [Length(0, int.MaxValue)]
    public virtual ATMStatus? Status { get; set; }

    public static ATM FromRequest(ATMRequest request)
    {
        return new ATM
        {
            Id = request.Id,
            TerminalId = request.TerminalId,
            Location = request.Location,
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
