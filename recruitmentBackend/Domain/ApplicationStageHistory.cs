
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Domain;

public class ApplicationStageHistory : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    public required virtual DateOnly ChangedAt { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Notes { get; set; }
    public virtual Application? Application { get; set; }
    public virtual PipelineStage? Stage { get; set; }

    public static ApplicationStageHistory FromRequest(ApplicationStageHistoryRequest request)
    {
        return new ApplicationStageHistory
        {
            Id = request.Id,
            ChangedAt = request.ChangedAt,
            Notes = request.Notes,
            Stage = request.Stage,
        };
    }

    public IEnumerable<ValidationResult> Validate(
        ValidationContext validationContext)
    {
        // TODO: Add custom business validation rules here.

        yield break;
    }
}
