
using recruitmentBackend.Contracts;
using recruitmentBackend.Domain;

using Microsoft.EntityFrameworkCore;

namespace recruitmentBackend.Persistence;

public class AssessmentRepository : IAssessmentRepository
{
    private readonly ApplicationDbContext _db;

    public AssessmentRepository(ApplicationDbContext db)
    {
        _db = db;
    }

    public async Task<Assessment?> GetByIdAsync(Guid id, CancellationToken cancellationToken)
    {
        return await _db.Assessments
            .Include(x => x.Application)
            .FirstOrDefaultAsync(x => x.Id == id, cancellationToken);
    }

    public async Task<IReadOnlyList<Assessment>> GetAllAsync(CancellationToken cancellationToken)
    {
        return await _db.Assessments
            .AsNoTracking()
            .Include(x => x.Application)
            .ToListAsync(cancellationToken);
    }

    public async Task AddAsync(Assessment assessment, CancellationToken cancellationToken)
    {
        _db.Assessments.Add(assessment);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task UpdateAsync(Assessment assessment, CancellationToken cancellationToken)
    {
        _db.Assessments.Update(assessment);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task DeleteAsync(Assessment assessment, CancellationToken cancellationToken)
    {
        _db.Assessments.Remove(assessment);
        await _db.SaveChangesAsync(cancellationToken);
    }

}
