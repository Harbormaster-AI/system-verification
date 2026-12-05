
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Domain;

public class Communication : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Subject { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Message { get; set; }
    [Required]
    public required virtual DateOnly SentAt { get; set; }
    public virtual Application? Application { get; set; }
    public virtual Recruiter? SenderRecruiter { get; set; }
    public virtual Candidate? RecipientCandidate { get; set; }
    public virtual CommunicationChannel? Channel { get; set; }
    public virtual CommunicationDirection? Direction { get; set; }

    public static Communication FromRequest(CommunicationRequest request)
    {
        return new Communication
        {
            Id = request.Id,
            Subject = request.Subject,
            Message = request.Message,
            SentAt = request.SentAt,
            Channel = request.Channel,
            Direction = request.Direction,
        };
    }

    public IEnumerable<ValidationResult> Validate(
        ValidationContext validationContext)
    {
        // TODO: Add custom business validation rules here.

        yield break;
    }
}
