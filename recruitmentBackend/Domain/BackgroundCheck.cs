
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Domain;

public class BackgroundCheck : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    public required virtual DateOnly RequestedAt { get; set; }
    [Required]
    public required virtual DateOnly CompletedAt { get; set; }
    [Required]
    public required virtual URL ReportUrl { get; set; }
    public virtual Application? Application { get; set; }
    public virtual Agency? Agency { get; set; }
    public virtual BackgroundCheckType? CheckType { get; set; }
    public virtual BackgroundCheckStatus? Status { get; set; }

    public static BackgroundCheck FromRequest(BackgroundCheckRequest request)
    {
        return new BackgroundCheck
        {
            Id = request.Id,
            RequestedAt = request.RequestedAt,
            CompletedAt = request.CompletedAt,
            ReportUrl = request.ReportUrl,
            CheckType = request.CheckType,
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
