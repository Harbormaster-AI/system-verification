
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Domain;

public class InterviewFeedback : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    public required virtual int Rating { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Comments { get; set; }
    [Required]
    public required virtual DateOnly SubmittedAt { get; set; }
    public virtual Interview? Interview { get; set; }
    public virtual Employee? Interviewer { get; set; }
    public virtual FeedbackRecommendation? Recommendation { get; set; }

    public static InterviewFeedback FromRequest(InterviewFeedbackRequest request)
    {
        return new InterviewFeedback
        {
            Id = request.Id,
            Rating = request.Rating,
            Comments = request.Comments,
            SubmittedAt = request.SubmittedAt,
            Recommendation = request.Recommendation,
        };
    }

    public IEnumerable<ValidationResult> Validate(
        ValidationContext validationContext)
    {
        // TODO: Add custom business validation rules here.

        yield break;
    }
}
