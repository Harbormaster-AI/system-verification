
using recruitmentBackend.Contracts;
using recruitmentBackend.Domain;

using Microsoft.EntityFrameworkCore;

namespace recruitmentBackend.Persistence;

public class WorkExperienceRepository : IWorkExperienceRepository
{
    private readonly ApplicationDbContext _db;

    public WorkExperienceRepository(ApplicationDbContext db)
    {
        _db = db;
    }

    public async Task<WorkExperience?> GetByIdAsync(Guid id, CancellationToken cancellationToken)
    {
        return await _db.WorkExperiences
            .Include(x => x.Resume)
            .FirstOrDefaultAsync(x => x.Id == id, cancellationToken);
    }

    public async Task<IReadOnlyList<WorkExperience>> GetAllAsync(CancellationToken cancellationToken)
    {
        return await _db.WorkExperiences
            .AsNoTracking()
            .Include(x => x.Resume)
            .ToListAsync(cancellationToken);
    }

    public async Task AddAsync(WorkExperience workExperience, CancellationToken cancellationToken)
    {
        _db.WorkExperiences.Add(workExperience);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task UpdateAsync(WorkExperience workExperience, CancellationToken cancellationToken)
    {
        _db.WorkExperiences.Update(workExperience);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task DeleteAsync(WorkExperience workExperience, CancellationToken cancellationToken)
    {
        _db.WorkExperiences.Remove(workExperience);
        await _db.SaveChangesAsync(cancellationToken);
    }

}
