
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Domain;

public class Assessment : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    public required virtual decimal Score { get; set; }
    [Required]
    public required virtual DateOnly TakenAt { get; set; }
    public virtual Application? Application { get; set; }
    public virtual AssessmentType? AssessmentType { get; set; }
    public virtual AssessmentStatus? Status { get; set; }

    public static Assessment FromRequest(AssessmentRequest request)
    {
        return new Assessment
        {
            Id = request.Id,
            Score = request.Score,
            TakenAt = request.TakenAt,
            AssessmentType = request.AssessmentType,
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
