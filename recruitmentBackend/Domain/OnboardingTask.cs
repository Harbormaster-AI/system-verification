
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Domain;

public class OnboardingTask : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string TaskName { get; set; }
    [Required]
    public required virtual DateOnly DueDate { get; set; }
    [Required]
    public required virtual bool Completed { get; set; }
    public virtual Employment? Employment { get; set; }
    public virtual Candidate? AssigneeCandidate { get; set; }
    public virtual Recruiter? AssigneeRecruiter { get; set; }
    public virtual Offer? RelatedOffer { get; set; }

    public static OnboardingTask FromRequest(OnboardingTaskRequest request)
    {
        return new OnboardingTask
        {
            Id = request.Id,
            TaskName = request.TaskName,
            DueDate = request.DueDate,
            Completed = request.Completed,
        };
    }

    public IEnumerable<ValidationResult> Validate(
        ValidationContext validationContext)
    {
        // TODO: Add custom business validation rules here.

        yield break;
    }
}
