using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Persistence;

public interface IInterviewFeedbackRepository
{
    Task<InterviewFeedback?> GetByIdAsync(Guid id, CancellationToken cancellationToken);
    Task<IReadOnlyList<InterviewFeedback>> GetAllAsync(CancellationToken cancellationToken);
    Task AddAsync(InterviewFeedback interviewFeedback, CancellationToken cancellationToken);
    Task UpdateAsync(InterviewFeedback interviewFeedback, CancellationToken cancellationToken);
    Task DeleteAsync(InterviewFeedback interviewFeedback, CancellationToken cancellationToken);


}
