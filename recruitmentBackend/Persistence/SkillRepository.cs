
using recruitmentBackend.Contracts;
using recruitmentBackend.Domain;

using Microsoft.EntityFrameworkCore;

namespace recruitmentBackend.Persistence;

public class SkillRepository : ISkillRepository
{
    private readonly ApplicationDbContext _db;

    public SkillRepository(ApplicationDbContext db)
    {
        _db = db;
    }

    public async Task<Skill?> GetByIdAsync(Guid id, CancellationToken cancellationToken)
    {
        return await _db.Skills
            .FirstOrDefaultAsync(x => x.Id == id, cancellationToken);
    }

    public async Task<IReadOnlyList<Skill>> GetAllAsync(CancellationToken cancellationToken)
    {
        return await _db.Skills
            .AsNoTracking()
            .ToListAsync(cancellationToken);
    }

    public async Task AddAsync(Skill skill, CancellationToken cancellationToken)
    {
        _db.Skills.Add(skill);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task UpdateAsync(Skill skill, CancellationToken cancellationToken)
    {
        _db.Skills.Update(skill);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task DeleteAsync(Skill skill, CancellationToken cancellationToken)
    {
        _db.Skills.Remove(skill);
        await _db.SaveChangesAsync(cancellationToken);
    }


    public async Task AddToResumesAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.Resumes
            .Where(resume =>
                request.ChildIds.Contains(resume.Id))
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    resume =>
                        EF.Property<Guid?>(
                            resume,
                            "OnboardingTask_Id"),
                    request.ParentId));
    }

    public async Task RemoveFromResumesAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.Resumes
            .Where(resume =>
                request.ChildIds.Contains(resume.Id) &&
                EF.Property<Guid?>(
                    resume,
                    "OnboardingTask_Id") == request.ParentId)
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    resume =>
                        EF.Property<Guid?>(
                            resume,
                            "OnboardingTask_Id"),
                    (Guid?)null));
    }

}
