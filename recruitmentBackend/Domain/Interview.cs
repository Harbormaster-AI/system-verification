
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Domain;

public class Interview : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    public required virtual DateOnly InterviewDate { get; set; }
    [Required]
    public required virtual TimeSpan Duration { get; set; }
    public virtual Application? Application { get; set; }
    public virtual ICollection<Employee> Interviewers { get; set; } = new List<Employee>();
    public virtual ICollection<InterviewFeedback> Feedback { get; set; } = new List<InterviewFeedback>();
    public virtual InterviewType? InterviewType { get; set; }
    public virtual InterviewMode? Mode { get; set; }
    public virtual InterviewOutcome? Outcome { get; set; }

    public static Interview FromRequest(InterviewRequest request)
    {
        return new Interview
        {
            Id = request.Id,
            InterviewDate = request.InterviewDate,
            Duration = request.Duration,
            InterviewType = request.InterviewType,
            Mode = request.Mode,
            Outcome = request.Outcome,
        };
    }

    public IEnumerable<ValidationResult> Validate(
        ValidationContext validationContext)
    {
        // TODO: Add custom business validation rules here.

        yield break;
    }
}
