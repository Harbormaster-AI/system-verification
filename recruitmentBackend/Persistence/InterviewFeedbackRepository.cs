
using recruitmentBackend.Contracts;
using recruitmentBackend.Domain;

using Microsoft.EntityFrameworkCore;

namespace recruitmentBackend.Persistence;

public class InterviewFeedbackRepository : IInterviewFeedbackRepository
{
    private readonly ApplicationDbContext _db;

    public InterviewFeedbackRepository(ApplicationDbContext db)
    {
        _db = db;
    }

    public async Task<InterviewFeedback?> GetByIdAsync(Guid id, CancellationToken cancellationToken)
    {
        return await _db.InterviewFeedbacks
            .Include(x => x.Interview)
            .Include(x => x.Interviewer)
            .FirstOrDefaultAsync(x => x.Id == id, cancellationToken);
    }

    public async Task<IReadOnlyList<InterviewFeedback>> GetAllAsync(CancellationToken cancellationToken)
    {
        return await _db.InterviewFeedbacks
            .AsNoTracking()
            .Include(x => x.Interview)
            .Include(x => x.Interviewer)
            .ToListAsync(cancellationToken);
    }

    public async Task AddAsync(InterviewFeedback interviewFeedback, CancellationToken cancellationToken)
    {
        _db.InterviewFeedbacks.Add(interviewFeedback);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task UpdateAsync(InterviewFeedback interviewFeedback, CancellationToken cancellationToken)
    {
        _db.InterviewFeedbacks.Update(interviewFeedback);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task DeleteAsync(InterviewFeedback interviewFeedback, CancellationToken cancellationToken)
    {
        _db.InterviewFeedbacks.Remove(interviewFeedback);
        await _db.SaveChangesAsync(cancellationToken);
    }

}
